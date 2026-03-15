package com.btm.task_app.domain.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.btm.task_app.domain.entity.TaskPriority;
import com.btm.task_app.domain.entity.TaskStatus;

public record TaskDto(
		UUID id,
		String title,
		String description,
		LocalDate dueDate,
		TaskPriority priority,
		TaskStatus status		
		) {

}
