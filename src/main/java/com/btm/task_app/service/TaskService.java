package com.btm.task_app.service;


import java.util.List;

import com.btm.task_app.domain.CreateTaskRequest;
import com.btm.task_app.domain.entity.Task;


public interface TaskService {
	
	 Task createTask(CreateTaskRequest request);
	 List<Task> listTasks();


}
