package com.example.mvptaskapp.models

enum class TaskStatus { DONE, IN_PROGRESS, TODO }

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val time: String,
    val status: TaskStatus
)