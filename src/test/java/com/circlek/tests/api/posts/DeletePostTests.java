package com.circlek.tests.api.posts;

import com.circlek.IntegrationTests;
import com.circlek.helpers.client.PostTestClient;
import com.circlek.tests.domain.models.Post;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


@Slf4j
class DeletePostTests extends IntegrationTests {

	@Test
	@DisplayName("DELETE /posts/{id} - Delete post and verify it no longer exists")
	public void deletePostSuccessfully() {

		Post post = providerFactory.postProvider().provide();
		int postId = post.getId();

		var statusResponse = postTestClient.deletePost(postId, PostTestClient.OK);
		assertEquals(PostTestClient.OK.value(), statusResponse.getStatusCode(), "Delete should return 200 OK");

		postTestClient.getPostById(postId, PostTestClient.OK_NOT_FOUND);
	}
}
