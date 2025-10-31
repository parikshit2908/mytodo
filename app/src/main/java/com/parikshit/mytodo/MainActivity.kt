package com.parikshit.mytodo

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.parikshit.mytodo.data.TaskDatabase
import com.parikshit.mytodo.databinding.ActivityMainBinding
import com.parikshit.mytodo.model.Task
import com.parikshit.mytodo.repository.TaskRepository
import com.parikshit.mytodo.ui.TaskAdapter
import com.parikshit.mytodo.viewmodel.TaskViewModel
import com.parikshit.mytodo.viewmodel.TaskViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TaskViewModel by viewModels {
        TaskViewModelFactory(TaskRepository(TaskDatabase.getDatabase(this).taskDao()))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = TaskAdapter { task -> viewModel.delete(task) }
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        binding.buttonAdd.setOnClickListener {
            val title = binding.editTextTask.text.toString()
            if (title.isNotEmpty()) {
                viewModel.insert(Task(title = title))
                binding.editTextTask.text.clear()
            }
        }

        lifecycleScope.launch {
            viewModel.allTasks.collectLatest { tasks ->
                adapter.setTasks(tasks)
            }
        }
    }
}
