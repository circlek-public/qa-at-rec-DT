package com.circlek.helpers.response;

import io.restassured.response.Response;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class ResponseWrapper<T> {
    private final Response response;
    private final Class<T> wrappingClass;

    public T getResponse() {
        return ResponseMapper.mapResponse(response, wrappingClass);
    }

    public List<T> getAllResponseList() {
        return ResponseMapper.mapResponseAsList(response, wrappingClass);
    }

}
