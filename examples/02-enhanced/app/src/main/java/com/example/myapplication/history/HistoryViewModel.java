package com.example.myapplication.history;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HistoryViewModel extends AndroidViewModel {
    private final BmiHistoryRepository repository;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final MutableLiveData<List<BmiRecord>> records = new MutableLiveData<>();
    private final MutableLiveData<Integer> demoInsertCount = new MutableLiveData<>();
    private final MutableLiveData<Boolean> error = new MutableLiveData<>(false);
    private volatile boolean cleared;

    public HistoryViewModel(@NonNull Application application) {
        super(application);
        repository = new BmiHistoryRepository(application);
    }
    public LiveData<List<BmiRecord>> getRecords() { return records; }
    public LiveData<Integer> getDemoInsertCount() { return demoInsertCount; }
    public LiveData<Boolean> getError() { return error; }
    public void consumeDemoCount() { demoInsertCount.setValue(null); }
    public void consumeError() { error.setValue(false); }

    public void loadRecords() {
        if (cleared) return;
        executor.execute(() -> {
            try {
                List<BmiRecord> result = repository.getLast30Days();
                mainHandler.post(() -> { if (!cleared) records.setValue(result); });
            } catch (RuntimeException e) { publishError(); }
        });
    }
    public void insertDemoRecords() {
        if (cleared) return;
        executor.execute(() -> {
            try {
                int inserted = repository.insertDemoRecords();
                List<BmiRecord> result = repository.getLast30Days();
                mainHandler.post(() -> {
                    if (!cleared) {
                        records.setValue(result);
                        demoInsertCount.setValue(inserted);
                    }
                });
            } catch (RuntimeException e) { publishError(); }
        });
    }
    private void publishError() {
        mainHandler.post(() -> { if (!cleared) error.setValue(true); });
    }
    @Override
    protected void onCleared() {
        cleared = true;
        mainHandler.removeCallbacksAndMessages(null);
        executor.execute(repository::close);
        executor.shutdown();
        super.onCleared();
    }
}
