package com.example.mvptaskapp.presenters

import com.example.mvptaskapp.models.Task
import com.example.mvptaskapp.models.TaskStatus

interface AddProjectView {
    fun showMessage(msg: String)
    fun closeView()
}

class AddProjectPresenter(
    private val view: AddProjectView,
    private val homePresenter: HomePresenter
) {
    fun addTask(title: String, description: String, time: String) {
        if (title.isNotEmpty() && description.isNotEmpty() && time.isNotEmpty()) {
            val task = Task(System.currentTimeMillis().toString(), title, description, time, TaskStatus.TODO)
            homePresenter.addTask(task)
            view.showMessage("Project added successfully")
            view.closeView()
        } else {
            view.showMessage("Please fill all fields")
        }
    }
}
