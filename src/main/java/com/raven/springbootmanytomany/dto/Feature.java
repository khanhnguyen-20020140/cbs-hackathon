package com.raven.springbootmanytomany.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Feature {
    private String id;
    private String title;
    private String type;       // ví dụ: "course", "book", "article"
    private String provider;
    private String difficulty; // "Beginner", "Intermediate", "Advanced"
    private String duration;   // thời lượng học
    private double rating;     // điểm đánh giá
    private String reason;     // lý do đề xuất
    private List<String> skills;
    private String url;
    private String thumbnail;
}
