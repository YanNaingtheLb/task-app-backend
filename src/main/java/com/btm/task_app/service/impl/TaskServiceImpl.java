package com.btm.task_app.service.impl;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.btm.task_app.domain.CreateTaskRequest;
import com.btm.task_app.domain.entity.Task;
import com.btm.task_app.domain.entity.TaskStatus;
import com.btm.task_app.repository.TaskRepository;
import com.btm.task_app.service.TaskService;

@Service
public class TaskServiceImpl implements TaskService{

	private final TaskRepository taskRepository;
	
	public TaskServiceImpl(TaskRepository taskRepository) {		
		this.taskRepository = taskRepository;		
	}
	
	
	@Override
	public Task createTask(CreateTaskRequest request) {
		// TODO Auto-generated method stub
		
		Instant now = Instant.now();
		Task task = new Task();
		task.setId(null);		
		task.setTitle(request.title());
		task.setDescription(request.description());
		task.setDueDate(request.dueDate());
		task.setTaskPriority(request.priority());
		task.setTaskStatus(TaskStatus.OPEN);
		task.setCreated(now);
		task.setUpdated(now);
		
		return taskRepository.save(task);
	}


	@Override
	public List<Task> listTasks() {
		// TODO Auto-generated method stub
		
		return taskRepository.findAll(Sort.by(Direction.ASC, "created"));
	}

}
