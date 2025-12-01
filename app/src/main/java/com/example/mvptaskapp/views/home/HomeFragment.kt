package com.example.mvptaskapp.views.home

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mvptaskapp.R
import com.example.mvptaskapp.models.Task
import com.example.mvptaskapp.presenters.HomePresenter
import com.example.mvptaskapp.presenters.HomeView
import com.example.mvptaskapp.views.add.AddProjectFragment
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.example.mvptaskapp.views.home.adapter.*;
class HomeFragment : Fragment(), HomeView {

    private lateinit var presenter: HomePresenter
    private lateinit var taskAdapter: TaskAdapter
    private lateinit var dateAdapter: DateAdapter
    private var selectedDateIndex = 2

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presenter = HomePresenter(this)

        val rvTasks = view.findViewById<RecyclerView>(R.id.rvTasks)
        taskAdapter = TaskAdapter(listOf())
        rvTasks.layoutManager = LinearLayoutManager(requireContext())
        rvTasks.adapter = taskAdapter

        val rvDates = view.findViewById<RecyclerView>(R.id.rvDates)
        val dates = generateDates()
        dateAdapter = DateAdapter(dates, selectedDateIndex) { position ->
            selectedDateIndex = position
            dateAdapter.selectedIndex = position
            dateAdapter.notifyDataSetChanged()
        }
        rvDates.layoutManager = LinearLayoutManager(requireContext(), RecyclerView.HORIZONTAL, false)
        rvDates.adapter = dateAdapter

        val fabAdd = view.findViewById<FloatingActionButton>(R.id.fabAdd)
        fabAdd.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, AddProjectFragment(presenter))
                .addToBackStack(null)
                .commit()
        }

        presenter.loadTasks()
    }

    override fun showTasks(tasks: List<Task>) {
        taskAdapter.update(tasks)
    }

    private fun generateDates(): List<String> {
        return listOf("May 23", "May 24", "May 25", "May 26", "May 27")
    }
}
