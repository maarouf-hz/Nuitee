package com.example.test.dto.review;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.Instant;

@Data
public class ReviewDto implements Serializable {
    @JsonProperty("review_id")
    private Long reviewId;
    @JsonProperty("average_score")
    private Integer averageScore;
    private String country;
    private String type;
    private String name;
    private Instant date;
    private String headline;
    private String language;
    private String pros;
    private String cons;
    private String source;
}
