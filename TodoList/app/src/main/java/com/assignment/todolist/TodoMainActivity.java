package com.assignment.todolist;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assignment.todolist.Adapter.TodosAdapter;
import com.assignment.todolist.entity.Todos;

import java.util.ArrayList;

public class TodoMainActivity extends AppCompatActivity {

    Toolbar toolbar;
    EditText edittext;
    Button addBtn;
    RecyclerView recyclerView;

    ArrayList<Todos> taskList;
    TodosAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_todo_main);

        toolbar = findViewById(R.id.toolbar);
        edittext = findViewById(R.id.edittext);
        addBtn = findViewById(R.id.addBtn);
        recyclerView = findViewById(R.id.recyclerView);

        taskList = new ArrayList<>();

        adapter = new TodosAdapter(taskList);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerView.setAdapter(adapter);

        addBtn.setOnClickListener(view -> {

            String task = edittext.getText()
                    .toString()
                    .trim();

            if (!task.isEmpty()) {

                taskList.add(new Todos(task));

                adapter.notifyItemInserted(
                        taskList.size() - 1
                );

                edittext.setText("");
            }
        });
    }
}