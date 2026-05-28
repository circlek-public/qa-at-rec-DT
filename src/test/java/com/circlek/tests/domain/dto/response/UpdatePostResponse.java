package com.circlek.tests.domain.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePostResponse {
    private int id;
    private String title;
    private String body;

    @JsonProperty("userId")
    private int userId;
}