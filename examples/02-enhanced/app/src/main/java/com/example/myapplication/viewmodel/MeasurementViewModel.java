package com.example.myapplication.viewmodel;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.myapplication.history.BmiHistoryRepository;
import com.example.myapplication.model.BmiCalculator;
import com.example.myapplication.storage.UserPreferencesRepository;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Owns a user submission. A Report render or rotation never calls save(). */
public class MeasurementViewModel extends AndroidViewModel {
    public enum Status { IDLE, SAVING, SUCCESS, ERROR }

    public static final class UiState {
        public final Status status;
        public final int age;
        public final boolean male;
        public final double heightCm;
        public final double weightKg;

        private UiState(Status status, int age, boolean male, double heightCm, double weightKg) {
            this.status = status;
            this.age = age;
            this.male = male;
            this.heightCm = heightCm;
            this.weightKg = weightKg;
        }
    }

    private final BmiHistoryRepository history;
    private final UserPreferencesRepository profile;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private final MutableLiveData<UiState> state =
            new MutableLiveData<>(new UiState(Status.IDLE, 0, true, 0, 0));
    private volatile boolean cleared;

    public MeasurementViewModel(@NonNull Application application) {
        super(application);
        history = new BmiHistoryRepository(application);
        profile = new UserPreferencesRepository(application);
    }

    public LiveData<UiState> getState() { return state; }

    public void save(int age, boolean male, double heightCm, double weightKg) {
        UiState old = state.getValue();
        if (cleared || (old != null && old.status == Status.SAVING)) return;
        state.setValue(new UiState(Status.SAVING, age, male, heightCm, weightKg));
        executor.execute(() -> {
            try {
                float rememberedHeight = (float) heightCm;
                if (!Float.isFinite(rememberedHeight) || rememberedHeight <= 0) {
                    throw new IllegalArgumentException("Height cannot be stored");
                }
                BmiCalculator.Result result = new BmiCalculator().calculate(age, male, heightCm, weightKg);
                history.saveTodayRecord(age, male ? "Male" : "Female", heightCm, weightKg, result.bmi);
                profile.saveProfile(age, male ? "Male" : "Female", rememberedHeight);
                publish(new UiState(Status.SUCCESS, age, male, heightCm, weightKg));
            } catch (RuntimeException e) {
                publish(new UiState(Status.ERROR, age, male, heightCm, weightKg));
            }
        });
    }

    private void publish(UiState value) {
        main.post(() -> { if (!cleared) state.setValue(value); });
    }

    /** Consume SUCCESS/ERROR once, so recreation does not repeat navigation or a toast. */
    public void markHandled() {
        state.setValue(new UiState(Status.IDLE, 0, true, 0, 0));
    }

    @Override
    protected void onCleared() {
        cleared = true;
        main.removeCallbacksAndMessages(null);
        // Close after earlier writes finish, never while SQLite is being used.
        executor.execute(history::close);
        executor.shutdown();
        super.onCleared();
    }
}
