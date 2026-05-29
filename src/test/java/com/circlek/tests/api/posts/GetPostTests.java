package com.circlek.tests.api.posts;

import com.circlek.IntegrationTests;
import com.circlek.helpers.client.PostTestClient;
import com.circlek.tests.domain.dto.response.GetAllPostResponse;
import com.circlek.tests.domain.dto.response.GetPostResponse;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import java.util.List;

import static com.circlek.helpers.client.PostTestClient.OK;
import static org.junit.jupiter.api.Assertions.*;

@Slf4j
class GetPostTests extends IntegrationTests {

	@Test
	@DisplayName("GET /posts - Get all posts and verify response structure")
	public void getAllPosts() {
		List<GetAllPostResponse> posts = postTestClient.getAllPosts(OK).getAllResponseList();

		assertAll("Verify posts list",
				() -> assertNotNull(posts, "Posts list should not be null"),
				() -> assertFalse(posts.isEmpty(), "Posts list should not be empty"),
				() -> assertAll("Verify first post",
						() -> assertTrue(posts.getFirst().getUserId() > 0, "User ID should be positive"),
						() -> assertTrue(posts.getFirst().getId() > 0, "ID should be positive"),
						() -> assertNotNull(posts.getFirst().getTitle(), "Title should not be null"),
						() -> assertFalse(posts.getFirst().getTitle().isBlank(), "Title should not be blank"),
						() -> assertNotNull(posts.getFirst().getBody(), "Body should not be null"),
						() -> assertFalse(posts.getFirst().getBody().isBlank(), "Body should not be blank"),
						() -> assertEquals(100, posts.size(), "Should return 100 posts")
				)
		);
	}

	@Test
	@DisplayName("GET /posts/{id} - Get post by id and verify response structure")
	public void getPostsById() {
		int postId = 1;

		GetPostResponse getPostResponse = postTestClient.getPostById(postId, PostTestClient.OK).getResponse();

		assertAll("Verify post fields",
				() -> assertNotNull(getPostResponse, "Post should not be null"),
				() -> assertTrue(getPostResponse.getUserId() > 0, "User ID should be positive"),
				() -> assertTrue(getPostResponse.getId() > 0, "ID should be positive"),
				() -> assertNotNull(getPostResponse.getTitle(), "Title should not be null"),
				() -> assertFalse(getPostResponse.getTitle().isBlank(), "Title should not be blank"),
				() -> assertNotNull(getPostResponse.getBody(), "Body should not be null"),
				() -> assertFalse(getPostResponse.getBody().isBlank(), "Body should not be blank")
		);
	}
}
