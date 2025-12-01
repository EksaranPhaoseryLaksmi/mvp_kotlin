package com.example.mvptaskapp.repositories

import com.example.mvptaskapp.models.Task
import com.example.mvptaskapp.models.TaskStatus

object TaskRepository {
    private val tasks = mutableListOf<Task>()

    init {
        tasks.add(Task("1", "Market Research", "Grocery shopping app", "10:00 AM", TaskStatus.DONE))
        tasks.add(Task("2", "Competitive Analysis", "Grocery shopping app", "12:00 PM", TaskStatus.IN_PROGRESS))
        tasks.add(Task("3", "Create Wireframe", "Uber Eats redesign", "07:00 PM", TaskStatus.TODO))
        tasks.add(Task("4", "Pitch Design Sprint", "About design sprint", "09:00 PM", TaskStatus.TODO))
    }

    fun getAll(): List<Task> = tasks.toList()

    fun addTask(task: Task) {
        tasks.add(0, task)
    }
}
