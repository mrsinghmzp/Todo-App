package com.assignment.todolist.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "task_manager")
public class Todos {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String task;
    private boolean completed;

    public Todos() {
    }

    // Constructor for new tasks
    public Todos(String task) {
        this.task = task;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "Todos{" +
                "id=" + id +
                ", task='" + task + '\'' +
                ", completed=" + completed +
                '}';
    }
}