package com.arpit.agentictaskmanager.dto;

import lombok.*;


@Data
@Getter
@Setter
public class TaskDTO {
    private Long id;
    private String name;
    private String description;
}
