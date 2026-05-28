package com.circlek.helpers.response;

import io.restassured.response.Response;

import java.util.List;

public class ResponseMapper {

    public static <T> T mapResponse(Response response, Class<T> output) {
        return response
                .jsonPath()
                .getObject("$", output);

    }

    public static <T> List<T> mapResponseAsList(Response response, Class<T> output) {
        return response
                .jsonPath()
                .getList("$", output);
    }
}

