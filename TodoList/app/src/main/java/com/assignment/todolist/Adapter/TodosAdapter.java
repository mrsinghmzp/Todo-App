package com.assignment.todolist.Adapter;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.assignment.todolist.R;
import com.assignment.todolist.entity.Todos;

import java.util.Collections;
import java.util.List;

public class TodosAdapter extends RecyclerView.Adapter<TodosAdapter.TodoViewHolder> {

    private List<Todos> taskList;

    public TodosAdapter(List<Todos> taskList) {
        this.taskList = taskList;
    }

    @NonNull
    @Override
    public TodoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.list, parent, false);

        return new TodoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TodoViewHolder holder, int position) {

        Todos todo = taskList.get(position);

        // Show task text
        holder.txtTask.setText(todo.getTask());

        // Show checkbox state
        holder.checkTask.setOnCheckedChangeListener(null);

        holder.checkTask.setChecked(todo.isCompleted());

        holder.checkTask.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    todo.setCompleted(isChecked);

                    Collections.sort(taskList,
                            (t1, t2) ->
                                    Boolean.compare(
                                            t1.isCompleted(),
                                            t2.isCompleted()
                                    ));

                    holder.itemView.post(this::notifyDataSetChanged);
                });

        // Strike-through completed tasks
        if (todo.isCompleted()) {

            holder.txtTask.setPaintFlags(
                    holder.txtTask.getPaintFlags()
                            | Paint.STRIKE_THRU_TEXT_FLAG
            );

        } else {

            holder.txtTask.setPaintFlags(
                    holder.txtTask.getPaintFlags()
                            & (~Paint.STRIKE_THRU_TEXT_FLAG)
            );
        }

        // Checkbox click
        holder.checkTask.setOnCheckedChangeListener((buttonView, isChecked) -> {

            todo.setCompleted(isChecked);

            // Move completed tasks to bottom
            Collections.sort(taskList,
                    (t1, t2) -> Boolean.compare(
                            t1.isCompleted(),
                            t2.isCompleted()
                    ));

            holder.itemView.post(() -> {
                notifyDataSetChanged();
            });
        });

        // Delete button click
        holder.btnDelete.setOnClickListener(v -> {

            int currentPosition = holder.getAdapterPosition();

            if (currentPosition != RecyclerView.NO_POSITION) {

                taskList.remove(currentPosition);

                notifyItemRemoved(currentPosition);
            }
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public static class TodoViewHolder extends RecyclerView.ViewHolder {

        CheckBox checkTask;
        TextView txtTask;
        ImageButton btnDelete;

        public TodoViewHolder(@NonNull View itemView) {
            super(itemView);

            checkTask = itemView.findViewById(R.id.checkTask);
            txtTask = itemView.findViewById(R.id.txtTask);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}