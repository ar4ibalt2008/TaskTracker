package com.TaskTrecker.models;

import com.TaskTrecker.entities.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Setter;
import lombok.Getter;


@Data
public class TaskDTO {
    @NotBlank
    private String title;
    private String description;
    private TaskStatus status;
}
