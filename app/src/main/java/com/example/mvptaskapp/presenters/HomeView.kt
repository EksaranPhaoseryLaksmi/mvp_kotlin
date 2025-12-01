package com.example.mvptaskapp.presenters

import com.example.mvptaskapp.models.Task

interface HomeView {
    fun showTasks(tasks: List<Task>)
}
