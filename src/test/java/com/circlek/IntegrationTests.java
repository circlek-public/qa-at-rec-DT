package com.circlek;

import com.circlek.helpers.client.PostTestClient;
import com.circlek.helpers.providers.ProviderFactory;
import io.restassured.RestAssured;
import io.restassured.config.MatcherConfig;
import lombok.extern.slf4j.Slf4j;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static io.restassured.config.MatcherConfig.ErrorDescriptionType.HAMCREST;


@Slf4j
@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class IntegrationTests {

    @Autowired
    protected ProviderFactory providerFactory;

    @Autowired
    protected PostTestClient postTestClient;

    @Value("${urls.placeholder}")
    private String url;

    protected Faker faker = new Faker();

    @BeforeEach
    public void beforeEach() {
        RestAssured.baseURI = url;
    }

    @BeforeAll
    public static void beforeAll() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        RestAssured.config = RestAssured.config().matcherConfig(new MatcherConfig(HAMCREST));
    }
}
