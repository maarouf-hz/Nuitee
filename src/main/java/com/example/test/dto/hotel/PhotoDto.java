package com.example.test.dto.hotel;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class PhotoDto {
    @JsonProperty("url")
    private String url;
    @JsonProperty("hd_url")
    private String hdUrl;
    @JsonProperty("image_description")
    private String imageDescription;
    @JsonProperty("image_class1")
    private String imageClass1;
    @JsonProperty("image_class2")
    private String imageClass2;
    @JsonProperty("main_photo")
    private boolean mainPhoto;
    private Double score;
    @JsonProperty("class_id")
    private Integer classId;
    @JsonProperty("class_order")
    private Integer classOrder;
}
