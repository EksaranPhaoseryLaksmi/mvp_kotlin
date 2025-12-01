package com.example.mvptaskapp.views.add

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.mvptaskapp.R
import com.example.mvptaskapp.models.Task
import com.example.mvptaskapp.models.TaskStatus
import com.example.mvptaskapp.presenters.HomePresenter

class AddProjectFragment(private val presenter: HomePresenter) : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_project, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etTitle = view.findViewById<EditText>(R.id.etProjectTitle)
        val etDescription = view.findViewById<EditText>(R.id.etProjectDescription)
        val etTime = view.findViewById<EditText>(R.id.etProjectTime)
        val btnAdd = view.findViewById<Button>(R.id.btnAddProject)

        btnAdd.setOnClickListener {
            val title = etTitle.text.toString()
            val desc = etDescription.text.toString()
            val time = etTime.text.toString()

            if (title.isNotEmpty() && desc.isNotEmpty() && time.isNotEmpty()) {
                presenter.addTask(Task(
                    id = System.currentTimeMillis().toString(),
                    title = title,
                    description = desc,
                    time = time,
                    status = TaskStatus.TODO
                ))
                parentFragmentManager.popBackStack()
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
