package com.rmspl.todo;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements TodoAdapter.OnTodoClickListener {

    public EditText editText, endtime, starttime;
    public Button addbtn;
    public RecyclerView recyclerView;
    public Dbhelper db;
    public TodoAdapter adapter;
    public ArrayList<Todo> todolistdata;
    public TextView noitemtext;
    public Toolbar toolbar;
    private LanguageManager languageManager;
    private DatePickerManager datePickerManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        languageManager = new LanguageManager(this);
        datePickerManager = new DatePickerManager(this);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        editText = findViewById(R.id.editText);
        starttime = findViewById(R.id.start_time);
        endtime = findViewById(R.id.end_time);
        addbtn = findViewById(R.id.addBtn);
        recyclerView = findViewById(R.id.recyclerView);
        noitemtext = findViewById(R.id.no_item_text);

        db = new Dbhelper(MainActivity.this);

        todolistdata = new ArrayList<>();
        adapter = new TodoAdapter(todolistdata, this);
        recyclerView.setAdapter(adapter);

        loaddata();

        // Date Picker for Start Time
        starttime.setOnClickListener(v -> datePickerManager.showDatePicker(starttime));

        // Date Picker for End Time
        endtime.setOnClickListener(v -> datePickerManager.showDatePicker(endtime));


        //add button click event
        addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String task = editText.getText().toString().trim();
                String startStr = starttime.getText().toString().trim();
                String endStr = endtime.getText().toString().trim();

                if (task.isEmpty() || startStr.isEmpty() || endStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, getString(R.string.fill_all_fields), Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    // Stripping non-numeric for your current INTEGER DB schema (dd/mm/yyyy -> ddmmyyyy)
                    int start = Integer.parseInt(startStr.replaceAll("[^0-9]", ""));
                    int end = Integer.parseInt(endStr.replaceAll("[^0-9]", ""));

                    if (start > end) {
                        Toast.makeText(MainActivity.this, getString(R.string.start_less_end), Toast.LENGTH_SHORT).show();
                    } else {
                        boolean success = db.insertdata(task, start, end);
                        if (success) {
                            Toast.makeText(MainActivity.this, getString(R.string.task_added_successfully), Toast.LENGTH_SHORT).show();
                            loaddata();
                            edittextclear();
                        } else {
                            Toast.makeText(MainActivity.this, getString(R.string.task_not_added), Toast.LENGTH_SHORT).show();
                        }
                    }
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, getString(R.string.please_ent_valid_nub), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_change_language) {
            languageManager.showLanguageDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onEditClick(Todo todo) {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle(getString(R.string.update_task));
        builder.setCancelable(false);
        View view = getLayoutInflater().inflate(R.layout.show_dialog, null);
        EditText editTask = view.findViewById(R.id.edit_task_name);
        EditText editStart = view.findViewById(R.id.edit_start_time);
        EditText editEnd = view.findViewById(R.id.edit_end_time);
        Button btnUpdate = view.findViewById(R.id.btn_update);
        Button btndialogcancel = view.findViewById(R.id.btn_dialog_cancel);

        editTask.setText(todo.task);
        editStart.setText(formatDateForDisplay(todo.start_time));
        editEnd.setText(formatDateForDisplay(todo.end_time));

        // Use Manager for update dialog as well
        editStart.setOnClickListener(v -> datePickerManager.showDatePicker(editStart));
        editEnd.setOnClickListener(v -> datePickerManager.showDatePicker(editEnd));

        builder.setView(view);
        AlertDialog dialog = builder.create();

        btnUpdate.setOnClickListener(v -> {
            String task = editTask.getText().toString().trim();
            String startStr = editStart.getText().toString().trim();
            String endStr = editEnd.getText().toString().trim();

            if (task.isEmpty() || startStr.isEmpty() || endStr.isEmpty()) {
                Toast.makeText(MainActivity.this, getString(R.string.fill_all_fields), Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int start = Integer.parseInt(startStr.replaceAll("[^0-9]", ""));
                int end = Integer.parseInt(endStr.replaceAll("[^0-9]", ""));

                if(start > end){
                    Toast.makeText(MainActivity.this, getString(R.string.start_less_end), Toast.LENGTH_SHORT).show();
                } else {
                    boolean success = db.updatedata(todo.id, task, start, end);
                    if (success) {
                        Toast.makeText(MainActivity.this, getString(R.string.task_updated_successfully), Toast.LENGTH_SHORT).show();
                        loaddata();
                        dialog.dismiss();
                    } else {
                        Toast.makeText(MainActivity.this, getString(R.string.update_failed), Toast.LENGTH_SHORT).show();
                    }
                }
            } catch (Exception e) {
                Toast.makeText(MainActivity.this, getString(R.string.invalid_num_formate), Toast.LENGTH_SHORT).show();
            }
        });

        if (btndialogcancel != null) {
            btndialogcancel.setOnClickListener(v -> dialog.dismiss());
        } else {
            builder.setNegativeButton(getString(R.string.cancel_btn), (d, w) -> d.dismiss());
        }

        dialog.show();
    }

    private String formatDateForDisplay(int dateInt) {
        String s = String.valueOf(dateInt);
        if (s.length() == 7) s = "0" + s;
        if (s.length() == 8) {
            return s.substring(0, 2) + "/" + s.substring(2, 4) + "/" + s.substring(4);
        }
        return s;
    }

    @Override
    public void onItemLongClick(Todo todo) {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle(getString(R.string.Delete_Task));
        builder.setMessage(getString(R.string.are_you_delete));
        builder.setPositiveButton(getString(R.string.ok_btn), (dialog, which) -> {
            boolean success = db.deletedata(todo.id);
            if (success) {
                Toast.makeText(MainActivity.this, getString(R.string.task_deleted), Toast.LENGTH_SHORT).show();
                loaddata();
            }
        });
        builder.setNegativeButton(getString(R.string.cancel_btn), null);
        builder.show();
    }

    public void edittextclear() {
        editText.setText("");
        starttime.setText("");
        endtime.setText("");
    }

    public void loaddata() {
        try {
            todolistdata = db.getdata();
            if (todolistdata != null) {
                adapter.updateData(todolistdata);
            }
            showtextinview();
        } catch (Exception e) {
            Log.d("errorgetdata", e.toString());
            e.printStackTrace();
        }
    }

    public void showtextinview() {
        if (noitemtext != null) {
            if (todolistdata == null || todolistdata.isEmpty()) {
                noitemtext.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                noitemtext.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
            }
        }
    }
}
