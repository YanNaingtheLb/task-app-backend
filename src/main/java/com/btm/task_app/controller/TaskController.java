package com.btm.task_app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.btm.task_app.domain.CreateTaskRequest;
import com.btm.task_app.domain.dto.CreateTaskRequestDto;
import com.btm.task_app.domain.dto.TaskDto;
import com.btm.task_app.domain.entity.Task;
import com.btm.task_app.mapper.TaskMapper;
import com.btm.task_app.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "/api/v1/tasks")
public class TaskController {
	
	private final TaskService taskService;
	private final TaskMapper taskMapper;
	
	public TaskController(TaskService taskService,TaskMapper mapper) {
		this.taskService = taskService;
		this.taskMapper = mapper;
		// TODO Auto-generated constructor stub
	}
	
	
	@PostMapping
	public ResponseEntity<TaskDto> createTask(
			@RequestBody 
			@Valid 
			CreateTaskRequestDto createTaskRequestDto){
		CreateTaskRequest createTaskRequest = taskMapper.fromDto(createTaskRequestDto);
		Task task = taskService.createTask(createTaskRequest);
		TaskDto taskDto = taskMapper.toDto(task);
		return new ResponseEntity<>(taskDto, HttpStatus.CREATED);
	}
	@GetMapping
	public ResponseEntity<List<TaskDto>> listTasks(){
		
		List<Task> taskList = taskService.listTasks();
		List<TaskDto> taskDtoList = taskList.stream().map(taskMapper::toDto).toList();		
		return ResponseEntity.ok(taskDtoList);
		
	}

}
