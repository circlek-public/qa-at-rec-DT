package com.circlek.helpers.client;

import com.circlek.helpers.response.ResponseWrapper;
import com.circlek.helpers.response.StatusResponse;
import com.circlek.tests.domain.dto.request.CreatePostPayload;
import com.circlek.tests.domain.dto.request.UpdatePostPayload;
import com.circlek.tests.domain.dto.response.*;
import io.restassured.http.ContentType;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import static io.restassured.RestAssured.given;

@Component
@RequiredArgsConstructor
public class PostTestClient {

    public static final HttpStatus OK = HttpStatus.OK;
    public static final HttpStatus CREATED = HttpStatus.CREATED;
    public static final HttpStatus OK_NOT_FOUND = HttpStatus.NOT_FOUND;

    public ResponseWrapper<GetAllPostResponse> getAllPosts(HttpStatus status) {
        var response = given()
                .accept("application/json")
                .contentType(ContentType.JSON)
                .when()
                .log().all()
                .get("/posts")
                .then()
                .statusCode(status.value())
                .log().all()
                .extract()
                .response();

        return new ResponseWrapper<>(response, GetAllPostResponse.class);
    }

    public ResponseWrapper<GetPostResponse> getPostById(long postId, HttpStatus status) {
        var response = given()
                .accept("application/json")
                .contentType(ContentType.JSON)
                .pathParam("postId", postId)
                .when()
                .log().all()
                .get("/posts/{postId}")
                .then()
                .statusCode(status.value())
                .log().all()
                .extract()
                .response();

        return new ResponseWrapper<>(response, GetPostResponse.class);
    }

    public ResponseWrapper<CreatePostResponse> createPost(CreatePostPayload payload, HttpStatus status) {
        var response = given()
                .accept("application/json")
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .log().all()
                .post("/posts")
                .then()
                .statusCode(status.value())
                .log().all()
                .extract()
                .response();

        return new ResponseWrapper<>(response, CreatePostResponse.class);
    }

    public ResponseWrapper<UpdatePostResponse> updatePost(long postId, UpdatePostPayload payload, HttpStatus status) {
        var response = given()
                .accept("application/json")
                .contentType(ContentType.JSON)
                .pathParam("postId", postId)
                .body(payload)
                .when()
                .log().all()
                .put("/posts/{postId}")
                .then()
                .statusCode(status.value())
                .log().all()
                .extract()
                .response();

        return new ResponseWrapper<>(response, UpdatePostResponse.class);
    }

    public ResponseWrapper<PathPostResponse> patchPost(long postId, Object payload, HttpStatus status) {
        var response = given()
                .accept("application/json")
                .contentType(ContentType.JSON)
                .pathParam("postId", postId)
                .body(payload)
                .when()
                .log().all()
                .patch("/posts/{postId}")
                .then()
                .statusCode(status.value())
                .log().all()
                .extract()
                .response();

        return new ResponseWrapper<>(response, PathPostResponse.class);
    }

    public StatusResponse deletePost(long postId, HttpStatus status) {
        var response = given()
                .accept("application/json")
                .pathParam("postId", postId)
                .when()
                .delete("/posts/{postId}")
                .then()
                .statusCode(status.value())
                .log().all()
                .extract()
                .response();

        return new StatusResponse(response.getStatusCode(), response.getBody().asString());
    }

}
