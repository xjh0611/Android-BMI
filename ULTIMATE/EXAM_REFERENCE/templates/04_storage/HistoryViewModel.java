package com.example.bmi.history;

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

    public HistoryViewModel(@NonNull Application application) {
        super(application);
        repository = new BmiHistoryRepository(application);
    }

    public LiveData<List<BmiRecord>> getRecords() {
        return records;
    }

    public LiveData<Integer> getDemoInsertCount() {
        return demoInsertCount;
    }

    public void loadRecords() {
        executor.execute(() -> {
            List<BmiRecord> result = repository.getLast30Days();
            mainHandler.post(() -> records.setValue(result));
        });
    }

    public void insertDemoRecords() {
        executor.execute(() -> {
            int inserted = repository.insertDemoRecords();
            List<BmiRecord> result = repository.getLast30Days();
            mainHandler.post(() -> {
                demoInsertCount.setValue(inserted);
                records.setValue(result);
            });
        });
    }

    @Override
    protected void onCleared() {
        executor.shutdownNow();
        repository.close();
        super.onCleared();
    }
}
