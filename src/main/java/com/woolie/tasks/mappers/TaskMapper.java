package com.woolie.tasks.mappers;

import com.woolie.tasks.domain.dto.TaskDto;
import com.woolie.tasks.domain.entities.Task;

public interface TaskMapper {
    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
