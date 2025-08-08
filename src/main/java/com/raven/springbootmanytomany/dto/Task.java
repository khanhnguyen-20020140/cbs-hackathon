package com.raven.springbootmanytomany.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {
    private String id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private String type;
    private String dueDate;
    private String startDate;
    private Integer estimatedHours;
    private Integer actualHours;
    private List<String> tags;
    private String createdAt;
    private String updatedAt;
}

