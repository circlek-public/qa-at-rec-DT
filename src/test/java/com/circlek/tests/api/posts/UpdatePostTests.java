package com.circlek.tests.api.posts;


import com.circlek.IntegrationTests;
import com.circlek.tests.domain.dto.request.UpdatePostPayload;
import com.circlek.tests.domain.dto.response.PathPostResponse;
import com.circlek.tests.domain.dto.response.UpdatePostResponse;
import com.circlek.tests.domain.models.Post;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.circlek.helpers.client.PostTestClient.*;
import static org.junit.jupiter.api.Assertions.*;

@Slf4j
class UpdatePostTests extends IntegrationTests {

	@Test
	@DisplayName("PATCH /posts/{id} - Update post by path successfully")
	public void updatePostByPathSuccessfully() {
		Post post = providerFactory.postProvider().provide();
		int postId = post.getId();

		UpdatePostPayload payload = UpdatePostPayload.builder()
				.id(postId)
				.title(faker.zodiac().sign())
				.body(faker.futurama().quote())
				.userId(faker.number().numberBetween(1, 10))
				.build();

		PathPostResponse response = postTestClient.patchPost(postId, payload, OK).getResponse();

		assertAll("Verify updated post response",
				() -> assertNotNull(response, "Response should not be null"),
				() -> assertEquals(postId, response.getId(), "ID should match"),
				() -> assertEquals(payload.getUserId(), response.getUserId(), "User ID should match"),
				() -> assertEquals(payload.getTitle(), response.getTitle(), "Title should match"),
				() -> assertEquals(payload.getBody(), response.getBody(), "Body should match")
		);
	}

	@Test
	@DisplayName("PUT /posts/{id} - Update post by put successfully")
	public void updatePostByPutSuccessfully() {
		int postId = 2;

		UpdatePostPayload payload = UpdatePostPayload.builder()
				.title(faker.zodiac().sign())
				.build();

		UpdatePostResponse response = postTestClient.updatePost(postId, payload, OK).getResponse();

		assertAll("Verify updated post response",
				() -> assertNotNull(response, "Response should not be null"),
				() -> assertEquals(postId, response.getId(), "ID should match"),
				() -> assertEquals(payload.getUserId(), response.getUserId(), "User ID should match"),
				() -> assertEquals(payload.getTitle(), response.getTitle(), "Title should match"),
				() -> assertEquals(payload.getBody(), response.getBody(), "Body should match")
		);
	}

}
