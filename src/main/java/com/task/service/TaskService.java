package com.task.service;

import com.task.domain.CreateTaskRequest;
import com.task.domain.UpdateTaskRequest;
import com.task.domain.entity.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {

  Task createTask(CreateTaskRequest request);

  List<Task> listTasks();

  Task updateTask(UUID taskId, UpdateTaskRequest request);

  void deleteTask(UUID taskId);

}
