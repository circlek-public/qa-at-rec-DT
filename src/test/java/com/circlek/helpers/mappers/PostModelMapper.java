package com.circlek.helpers.mappers;


import com.circlek.tests.domain.dto.response.CreatePostResponse;
import com.circlek.tests.domain.models.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostModelMapper {

    public Post map(CreatePostResponse response) {
        return Post.builder()
                .id(response.getId())
                .title(response.getTitle())
                .body(response.getBody())
                .userId(response.getUserId())
                .build();
    }
}
