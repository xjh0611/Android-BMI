package com.example.myapplication;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.records.DailyChartView;
import com.example.myapplication.records.Money;
import com.example.myapplication.records.Record;
import com.example.myapplication.records.RecordsDb;
import com.example.myapplication.records.RecordsViewModel;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private static final int MENU_EDIT = 101;
    private static final int MENU_DELETE = 102;
    private static final int MENU_SHARE = 103;
    private EditText ownerET, keywordET, titleET, amountET;
    private Button monthButton, dateButton, saveButton, cancelButton, searchButton, demoButton;
    private Spinner sortSpinner;
    private TextView summaryView, statusView;
    private DailyChartView chart;
    private ArrayAdapter<String> adapter;
    private final List<Record> rows = new ArrayList<>();
    private RecordsViewModel viewModel;
    private SharedPreferences preferences;
    private String owner, month, day, activeKeyword = "";
    private boolean amountSort, busy;
    private long editingId = -1;
    private long handledNotice;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle(R.string.app_name);
        ownerET = findViewById(R.id.ownerET);
        keywordET = findViewById(R.id.keywordET);
        titleET = findViewById(R.id.titleET);
        amountET = findViewById(R.id.amountET);
        monthButton = findViewById(R.id.monthButton);
        dateButton = findViewById(R.id.dateButton);
        saveButton = findViewById(R.id.saveButton);
        cancelButton = findViewById(R.id.cancelButton);
        searchButton = findViewById(R.id.searchButton);
        demoButton = findViewById(R.id.demoButton);
        sortSpinner = findViewById(R.id.sortSpinner);
        summaryView = findViewById(R.id.summaryView);
        statusView = findViewById(R.id.statusView);
        chart = findViewById(R.id.dailyChart);
        ListView list = findViewById(R.id.recordsList);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        list.setAdapter(adapter);
        registerForContextMenu(list);
        list.setOnItemClickListener((parent, view, position, id) -> {
            if (!busy) edit(rows.get(position));
        });

        preferences = getSharedPreferences("records_profile", MODE_PRIVATE);
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Calendar.getInstance().getTime());
        if (savedInstanceState == null) {
            owner = preferences.getString("owner", "user1");
            month = today.substring(0, 7);
            day = today;
        } else {
            owner = savedInstanceState.getString("owner", "user1");
            month = savedInstanceState.getString("month", today.substring(0, 7));
            day = savedInstanceState.getString("day", today);
            editingId = savedInstanceState.getLong("editing_id", -1);
            activeKeyword = savedInstanceState.getString("active_keyword", "");
            amountSort = savedInstanceState.getBoolean("amount_sort");
            handledNotice = savedInstanceState.getLong("notice", 0);
        }
        ownerET.setText(owner);
        keywordET.setText(activeKeyword);
        sortSpinner.setSelection(amountSort ? 1 : 0);
        // Restore editor drafts before attaching the observer, so a pending
        // successful save can clear them once without system restoration undoing it.
        if (savedInstanceState != null) {
            ownerET.setText(savedInstanceState.getString("draft_owner", owner));
            keywordET.setText(savedInstanceState.getString("draft_keyword", activeKeyword));
            titleET.setText(savedInstanceState.getString("draft_title", ""));
            amountET.setText(savedInstanceState.getString("draft_amount", ""));
            sortSpinner.setSelection(savedInstanceState.getInt("draft_sort", amountSort ? 1 : 0));
        }
        updateDateButtons();
        saveButton.setText(editingId < 0 ? R.string.add_record : R.string.update_record);

        viewModel = new ViewModelProvider(this).get(RecordsViewModel.class);
        viewModel.getState().observe(this, this::render);
        searchButton.setOnClickListener(view -> query());
        saveButton.setOnClickListener(view -> save());
        cancelButton.setOnClickListener(view -> clearEditor());
        monthButton.setOnClickListener(view -> chooseDate(true));
        dateButton.setOnClickListener(view -> chooseDate(false));
        demoButton.setOnClickListener(view -> new AlertDialog.Builder(this)
                .setTitle(R.string.demo_title)
                .setMessage(R.string.demo_message)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(android.R.string.ok, (dialog, which) -> {
                    owner = "DEMO";
                    activeKeyword = "";
                    ownerET.setText(owner);
                    keywordET.setText("");
                    preferences.edit().putString("owner", owner).apply();
                    viewModel.demo();
                }).show());
        if (viewModel.getState().getValue() == null) {
            // A new process starts a new ViewModel and a new event sequence.
            handledNotice = 0;
            viewModel.load(owner, month, activeKeyword, amountSort);
        }
    }

    private void query() {
        String newOwner = ownerET.getText().toString().trim();
        if (newOwner.isEmpty()) {
            ownerET.setError(getString(R.string.owner_required));
            return;
        }
        if (!newOwner.equals(owner)) clearEditor();
        owner = newOwner;
        activeKeyword = keywordET.getText().toString().trim();
        amountSort = sortSpinner.getSelectedItemPosition() == 1;
        preferences.edit().putString("owner", owner).apply();
        viewModel.load(owner, month, activeKeyword, amountSort);
    }

    private void save() {
        if (!ownerET.getText().toString().trim().equals(owner)) {
            ownerET.setError(getString(R.string.press_query_first));
            return;
        }
        String title = titleET.getText().toString().trim();
        if (title.isEmpty()) {
            titleET.setError(getString(R.string.title_required));
            return;
        }
        if (!RecordsDb.validDay(day)) {
            Toast.makeText(this, R.string.invalid_date, Toast.LENGTH_SHORT).show();
            return;
        }
        long cents;
        try {
            cents = Money.parsePositiveCents(amountET.getText().toString());
        } catch (IllegalArgumentException e) {
            amountET.setError(getString(R.string.amount_invalid));
            return;
        }
        viewModel.save(editingId, day, title, cents);
    }

    private void edit(Record row) {
        editingId = row.id;
        day = row.day;
        titleET.setText(row.title);
        amountET.setText(Money.format(row.amountCents));
        updateDateButtons();
        saveButton.setText(R.string.update_record);
        titleET.requestFocus();
    }

    private void clearEditor() {
        editingId = -1;
        titleET.setText("");
        amountET.setText("");
        saveButton.setText(R.string.add_record);
    }

    private void chooseDate(boolean forMonth) {
        if (forMonth && ownerET.getText().toString().trim().isEmpty()) {
            ownerET.setError(getString(R.string.owner_required));
            return;
        }
        String selected = forMonth ? month + "-01" : day;
        int year = Integer.parseInt(selected.substring(0, 4));
        int selectedMonth = Integer.parseInt(selected.substring(5, 7)) - 1;
        int selectedDay = Integer.parseInt(selected.substring(8, 10));
        DatePickerDialog picker = new DatePickerDialog(this, (view, y, m, d) -> {
            String value = String.format(Locale.US, "%04d-%02d-%02d", y, m + 1, d);
            if (forMonth) {
                month = value.substring(0, 7);
                updateDateButtons();
                query();
            } else {
                day = value;
                updateDateButtons();
            }
        }, year, selectedMonth, selectedDay);
        picker.setTitle(forMonth ? R.string.choose_month : R.string.choose_date);
        picker.show();
    }

    private void updateDateButtons() {
        monthButton.setText(getString(R.string.month_label, month));
        dateButton.setText(getString(R.string.date_label, day));
    }

    private void render(RecordsViewModel.State state) {
        if (state == null) return;
        busy = state.busy;
        for (View view : new View[]{ownerET, keywordET, titleET, amountET,
                monthButton, dateButton, saveButton, cancelButton, searchButton,
                demoButton, sortSpinner}) view.setEnabled(!busy);
        statusView.setText(busy ? R.string.loading :
                state.messageId == R.string.database_error ? R.string.database_error : R.string.list_help);
        rows.clear();
        rows.addAll(state.rows);
        adapter.clear();
        BigDecimal total = BigDecimal.ZERO;
        for (Record row : rows) {
            adapter.add(row.day + "  |  " + row.title + "  |  " + Money.format(row.amountCents));
            total = total.add(BigDecimal.valueOf(row.amountCents, 2));
        }
        adapter.notifyDataSetChanged();
        summaryView.setText(getString(R.string.summary, owner, month, rows.size(), total.toPlainString()));
        chart.setRecords(rows, month);
        if (state.noticeId != 0 && state.noticeId != handledNotice) {
            handledNotice = state.noticeId;
            Toast.makeText(this, state.messageId, Toast.LENGTH_LONG).show();
            if (state.clearEditor) clearEditor();
        }
    }

    @Override public void onCreateContextMenu(ContextMenu menu, View view, ContextMenu.ContextMenuInfo info) {
        super.onCreateContextMenu(menu, view, info);
        if (busy) return;
        AdapterView.AdapterContextMenuInfo rowInfo = (AdapterView.AdapterContextMenuInfo) info;
        if (rowInfo.position < 0 || rowInfo.position >= rows.size()) return;
        menu.setHeaderTitle(rows.get(rowInfo.position).title);
        menu.add(Menu.NONE, MENU_EDIT, 0, R.string.edit_record);
        menu.add(Menu.NONE, MENU_DELETE, 1, R.string.delete_record);
    }

    @Override public boolean onContextItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() != MENU_EDIT && item.getItemId() != MENU_DELETE) {
            return super.onContextItemSelected(item);
        }
        if (busy) return true;
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null || info.position < 0 || info.position >= rows.size()) return true;
        Record row = rows.get(info.position);
        if (item.getItemId() == MENU_EDIT) {
            edit(row);
        } else {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.delete_record)
                    .setMessage(getString(R.string.delete_confirm, row.title))
                    .setNegativeButton(android.R.string.cancel, null)
                    .setPositiveButton(android.R.string.ok, (dialog, which) -> viewModel.delete(row))
                    .show();
        }
        return true;
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(Menu.NONE, MENU_SHARE, 0, R.string.share_list);
        return true;
    }

    @Override public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() != MENU_SHARE) return super.onOptionsItemSelected(item);
        if (rows.isEmpty()) {
            Toast.makeText(this, R.string.no_records, Toast.LENGTH_SHORT).show();
            return true;
        }
        StringBuilder text = new StringBuilder(summaryView.getText());
        for (Record row : rows) {
            text.append('\n').append(row.day).append(" | ").append(row.title)
                    .append(" | ").append(Money.format(row.amountCents));
        }
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, text.toString());
        startActivity(Intent.createChooser(intent, getString(R.string.share_list)));
        return true;
    }

    @Override protected void onSaveInstanceState(@NonNull Bundle state) {
        state.putString("owner", owner);
        state.putString("month", month);
        state.putString("day", day);
        state.putString("active_keyword", activeKeyword);
        state.putBoolean("amount_sort", amountSort);
        state.putLong("editing_id", editingId);
        state.putLong("notice", handledNotice);
        state.putString("draft_owner", ownerET.getText().toString());
        state.putString("draft_keyword", keywordET.getText().toString());
        state.putString("draft_title", titleET.getText().toString());
        state.putString("draft_amount", amountET.getText().toString());
        state.putInt("draft_sort", sortSpinner.getSelectedItemPosition());
        super.onSaveInstanceState(state);
    }
}
