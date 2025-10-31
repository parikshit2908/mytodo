package com.parikshit.mytodo.repository

import com.parikshit.mytodo.data.TaskDao
import com.parikshit.mytodo.model.Task

class TaskRepository(private val taskDao: TaskDao) {
    val allTasks = taskDao.getAllTasks()

    suspend fun insert(task: Task) {
        taskDao.insertTask(task)
    }

    suspend fun delete(task: Task) {
        taskDao.deleteTask(task)
    }
}
