package com.btm.task_app.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.btm.task_app.domain.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID>{

	
	
	
}
