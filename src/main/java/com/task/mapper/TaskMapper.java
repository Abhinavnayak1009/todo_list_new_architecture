package com.task.mapper;

import com.task.domain.CreateTaskRequest;
import com.task.domain.UpdateTaskRequest;
import com.task.domain.dto.CreateTaskRequestDto;
import com.task.domain.dto.TaskDto;
import com.task.domain.dto.UpdateTaskRequestDto;
import com.task.domain.entity.Task;

public interface TaskMapper {

  CreateTaskRequest fromDto(CreateTaskRequestDto dto);

  UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);

  TaskDto toDto(Task task);

}
