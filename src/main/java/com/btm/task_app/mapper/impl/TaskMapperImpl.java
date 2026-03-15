package com.btm.task_app.mapper.impl;

import org.springframework.stereotype.Component;

import com.btm.task_app.domain.CreateTaskRequest;
import com.btm.task_app.domain.dto.CreateTaskRequestDto;
import com.btm.task_app.domain.dto.TaskDto;
import com.btm.task_app.domain.entity.Task;
import com.btm.task_app.mapper.TaskMapper;

@Component
public class TaskMapperImpl implements TaskMapper{

	@Override
	public CreateTaskRequest fromDto(CreateTaskRequestDto dto) {
		return new CreateTaskRequest(
				dto.title(), 
				dto.description(), 
				dto.dueDate(), 
				dto.priority());
	}
	
	
	@Override
	public TaskDto toDto(Task task) {
		// TODO Auto-generated method stub
		return new TaskDto(task.getId(),
				task.getTitle(), 
				task.getDescription(),
				task.getDueDate(), 
				task.getTaskPriority(), 
				task.getTaskStatus());
	}

}
