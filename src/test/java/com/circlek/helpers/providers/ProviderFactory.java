package com.circlek.helpers.providers;


import com.circlek.helpers.client.PostTestClient;
import com.circlek.helpers.mappers.PostModelMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProviderFactory {
    private final PostTestClient postTestClient;
    private final PostModelMapper postModelMapper;

    public PostProvider postProvider() {
        return new PostProvider(postTestClient, postModelMapper);
    }
}
