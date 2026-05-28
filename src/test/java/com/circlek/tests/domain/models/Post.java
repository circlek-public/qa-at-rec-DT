package com.circlek.tests.domain.models;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    private int id;

    @JsonProperty("userId")
    private long userId;

    @JsonProperty("title")
    private String title;

    private String body;
}
