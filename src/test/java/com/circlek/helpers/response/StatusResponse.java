package com.circlek.helpers.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class StatusResponse {
    private final int statusCode;
    private final String body;
}

