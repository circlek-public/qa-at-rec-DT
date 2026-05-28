package com.circlek.tests.api.posts;


import com.circlek.IntegrationTests;
import com.circlek.helpers.client.PostTestClient;
import com.circlek.tests.domain.dto.request.CreatePostPayload;
import com.circlek.tests.domain.dto.response.CreatePostResponse;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
class CreatePostTests extends IntegrationTests {

	@Test
	@DisplayName("POST /posts - Create post and verify response fields")
	public void createPostSuccessfully() {

		CreatePostPayload payload = CreatePostPayload.builder()
				.title(faker.zodiac().sign())
				.body(faker.futurama().quote())
				.userId(faker.number().numberBetween(1, 100))
				.build();

		CreatePostResponse response = postTestClient.createPost(payload, PostTestClient.CREATED).getResponse();

		assertAll("Verify created post fields",
				() -> assertEquals(payload.getUserId(), response.getUserId(), "User ID should match"),
				() -> assertEquals(payload.getTitle(), response.getTitle(), "Title should match"),
				() -> assertEquals(payload.getBody(), response.getBody(), "Body should match"),
				() -> assertTrue(response.getId() > 0, "ID should be greater than 0")
		);
	}

}
