package com.assignment.todolist.databases;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;

import com.assignment.todolist.entity.Todos;


@Database( entities = {Todos.class},
        version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract TaskDao taskDao();
}
