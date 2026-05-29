package api;

import config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class RestAssuredClient {
    private static final String BASE_URL = ConfigManager.getBaseUrl();
    private static final String TOKEN = ConfigManager.getToken();

    public RestAssuredClient() {
        RestAssured.baseURI = BASE_URL;
    }

    public Response post(String endpoint, Object payload, int expectedStatusCode) {
        return post(endpoint, payload, expectedStatusCode, null);
    }

    public Response post(String endpoint, Object payload, int expectedStatusCode, Map<String, String> queryParams) {
        RequestSpecification request =
                given()
                        .log().all()
                        .header("Authorization", "Bearer " + TOKEN)
                        .header("Accept", "application/vnd.github+json")
                        .contentType("application/json")
                        .body(payload);

        if (queryParams != null && !queryParams.isEmpty()) {
            request.queryParams(queryParams);
        }

        return request
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .statusCode(expectedStatusCode)
                .extract()
                .response();
    }

    public Response postWithToken(String endpoint, Object payload, int expectedStatusCode, String token) {
        return postWithToken(endpoint, payload, expectedStatusCode, token, null);
    }

    public Response postWithToken(String endpoint, Object payload, int expectedStatusCode, String token, Map<String, String> queryParams) {
        RequestSpecification request =
                given()
                        .log().all()
                        .header("Authorization", "Bearer " + token)
                        .header("Accept", "application/vnd.github+json")
                        .contentType("application/json")
                        .body(payload);

        if (queryParams != null && !queryParams.isEmpty()) {
            request.queryParams(queryParams);
        }

        return request
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .statusCode(expectedStatusCode)
                .extract()
                .response();
    }
}