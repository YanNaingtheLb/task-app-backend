package com.btm.task_app.mapper;

import com.btm.task_app.domain.CreateTaskRequest;
import com.btm.task_app.domain.dto.CreateTaskRequestDto;
import com.btm.task_app.domain.dto.TaskDto;
import com.btm.task_app.domain.entity.Task;

public interface TaskMapper {
	
	CreateTaskRequest fromDto(CreateTaskRequestDto dto);
	
	
	TaskDto toDto(Task task);
	

}
