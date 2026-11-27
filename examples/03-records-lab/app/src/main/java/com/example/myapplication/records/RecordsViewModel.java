package com.example.myapplication.records;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.myapplication.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public final class RecordsViewModel extends AndroidViewModel {
    public static final class State {
        public final List<Record> rows;
        public final boolean busy;
        public final int messageId;
        public final long noticeId;
        public final boolean clearEditor;

        State(List<Record> rows, boolean busy, int messageId, long noticeId, boolean clearEditor) {
            this.rows = Collections.unmodifiableList(new ArrayList<>(rows));
            this.busy = busy;
            this.messageId = messageId;
            this.noticeId = noticeId;
            this.clearEditor = clearEditor;
        }
    }

    private final RecordsDb db;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final MutableLiveData<State> state = new MutableLiveData<>();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final AtomicInteger requestId = new AtomicInteger();
    private volatile boolean closed;
    private String owner = "user1";
    private String month = "2026-01";
    private String keyword = "";
    private boolean byAmount;
    private long noticeCounter;

    public RecordsViewModel(@NonNull Application app) {
        super(app);
        db = new RecordsDb(app);
    }

    public LiveData<State> getState() { return state; }

    public void load(String owner, String month, String keyword, boolean byAmount) {
        this.owner = owner;
        this.month = month;
        this.keyword = keyword;
        this.byAmount = byAmount;
        run(null, 0, false);
    }

    public void save(long id, String day, String title, long cents) {
        final String currentOwner = owner;
        run(() -> db.save(id, currentOwner, day, title, cents), R.string.saved, true);
    }

    public void delete(Record row) {
        run(() -> db.delete(row.id, row.owner), R.string.deleted, true);
    }

    public void demo() {
        owner = "DEMO";
        keyword = "";
        final String currentMonth = month;
        run(() -> db.addDemoIfEmpty(currentMonth), R.string.demo_loaded, true);
    }

    private void run(Runnable operation, int successMessage, boolean clearEditor) {
        if (closed) return;
        final int ticket = requestId.incrementAndGet();
        final String selectedOwner = owner;
        final String selectedMonth = month;
        final String selectedKeyword = keyword;
        final boolean selectedSort = byAmount;
        // A new filter must not display another user's old rows while loading.
        state.setValue(new State(Collections.emptyList(), true, 0, 0, false));
        executor.execute(() -> {
            State next;
            try {
                if (operation != null) operation.run();
                List<Record> rows = db.query(selectedOwner, selectedMonth, selectedKeyword, selectedSort);
                next = new State(rows, false, successMessage,
                        successMessage == 0 ? 0 : ++noticeCounter, clearEditor);
            } catch (RuntimeException e) {
                next = new State(Collections.emptyList(), false,
                        R.string.database_error, ++noticeCounter, false);
            }
            final State completed = next;
            mainHandler.post(() -> {
                if (!closed && ticket == requestId.get()) state.setValue(completed);
            });
        });
    }

    @Override protected void onCleared() {
        closed = true;
        requestId.incrementAndGet();
        // Close on the same queue after already accepted operations finish.
        executor.execute(db::close);
        executor.shutdown();
        super.onCleared();
    }
}
