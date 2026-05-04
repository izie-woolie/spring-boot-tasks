package com.woolie.tasks.mappers;

import com.woolie.tasks.domain.dto.TaskListDto;
import com.woolie.tasks.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
