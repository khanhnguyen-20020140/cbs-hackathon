package com.raven.springbootmanytomany.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UiTask {
    private String id;
    private String type;        // ví dụ: "ui"
    private String title;
    private String description;
    private String impact;      // "high", "medium", "low"
    private String reasoning;
    private String action;
}

