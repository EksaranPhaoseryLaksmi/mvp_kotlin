package com.example.mvptaskapp.presenters

import com.example.mvptaskapp.models.Task
import com.example.mvptaskapp.models.TaskStatus
import com.example.mvptaskapp.repositories.TaskRepository

class HomePresenter(private val view: HomeView) {

    fun loadTasks() {
        val tasks = TaskRepository.getAll()
        view.showTasks(tasks)
    }

    fun addTask(task: Task) {
        TaskRepository.addTask(task)
        loadTasks()
    }
}
