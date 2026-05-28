package com.circlek.helpers.providers;


import com.circlek.helpers.client.PostTestClient;
import com.circlek.helpers.mappers.PostModelMapper;
import com.circlek.tests.domain.dto.request.CreatePostPayload;
import com.circlek.tests.domain.dto.response.CreatePostResponse;
import com.circlek.tests.domain.models.Post;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import net.datafaker.Faker;

import static com.circlek.helpers.client.PostTestClient.CREATED;

@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@Setter
@Accessors(chain = true)
public class PostProvider {
    private final PostTestClient postTestClient;
    private final PostModelMapper postModelMapper;
    private final Faker faker = new Faker();

    private String title = faker.zodiac().sign();
    private String body = faker.futurama().quote();
    private int userId = faker.number().numberBetween(0, 1000);

    public Post provide() {
        CreatePostPayload payload = CreatePostPayload.builder()
                .title(title)
                .body(body)
                .userId(userId)
                .build();
        CreatePostResponse response = postTestClient.createPost(payload, CREATED).getResponse();
        return postModelMapper.map(response);
    }
}
