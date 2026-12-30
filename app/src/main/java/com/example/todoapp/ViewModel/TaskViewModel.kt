package com.example.todoapp.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.Data.Room_database.TaskDatabase
import com.example.todoapp.Data.Room_database.TaskItem
import com.example.todoapp.Repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = TaskDatabase.getDataBase(application).taskDao()

    private val repository = TaskRepository(dao)

    val allTasks: StateFlow<List<TaskItem>> = repository.getAllTask()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addTask(task: TaskItem) {
        viewModelScope.launch {
            repository.insert(task)
        }
    }

    fun deleteTask(task: TaskItem) {
        viewModelScope.launch {
            repository.update(task)
        }
    }

    fun updateTask(task: TaskItem) {
        viewModelScope.launch {
            repository.delete(task)
        }
    }
}