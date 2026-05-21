package com.task.domain;

import java.time.LocalDate;

import com.task.domain.entity.TaskPriority;
import com.task.domain.entity.TaskStatus;

public record UpdateTaskRequest(
  String title,
  String description,
  LocalDate dueDate,
  TaskStatus status,
  TaskPriority priority
) {

}
