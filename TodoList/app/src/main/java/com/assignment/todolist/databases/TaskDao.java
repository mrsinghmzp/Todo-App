package com.assignment.todolist.databases;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.assignment.todolist.entity.Todos;

import java.util.List;
@Dao
public interface TaskDao {
    @Insert
    void insert(Todos todos);

    @Delete
    void delete(Todos todos);

    @Query("SELECT * FROM task_manager")
    List<Todos> getAllTodos();

}
