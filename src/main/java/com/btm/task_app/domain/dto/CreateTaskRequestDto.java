package com.btm.task_app.domain.dto;

import java.time.LocalDate;

import org.hibernate.validator.constraints.Length;

import com.btm.task_app.domain.entity.TaskPriority;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTaskRequestDto(
		@NotBlank(message = ERROR_MESSAGE_TITLE_LENGTH) 
		@Length(max = 255, message = ERROR_MESSAGE_TITLE_LENGTH) 
		String title,
		@Length(max = 1000, message = ERROR_MESSAGE_DESC_LENGTH) 
		@Nullable 
		String description, 
		
		@FutureOrPresent(message = ERROR_MESSAGE_DUE_DATE_FUTURE )
		@Nullable 
		LocalDate dueDate,
		@NotNull(message = ERROR_MESSAGE_TASK_PRIORITY)
		TaskPriority priority

) {

	private static final String ERROR_MESSAGE_TITLE_LENGTH = "Title must be between 1 and 255  characters";

	private static final String ERROR_MESSAGE_DESC_LENGTH = "Descriotion must be less than 1000 character.";

	private static final String ERROR_MESSAGE_DUE_DATE_FUTURE = "Due date must be in present or in future.";

	private static final String ERROR_MESSAGE_TASK_PRIORITY = 
			"Task priority must be provided.";


}
