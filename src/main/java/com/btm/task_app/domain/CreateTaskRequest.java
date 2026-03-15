package com.btm.task_app.domain;

import java.time.LocalDate;

import com.btm.task_app.domain.entity.TaskPriority;

public record CreateTaskRequest(
		String title,
		String description,
		LocalDate dueDate,
		TaskPriority priority) {

}
