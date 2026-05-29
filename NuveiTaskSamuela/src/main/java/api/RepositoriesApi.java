package api;

import io.restassured.response.Response;
import models.CreateRepoRequest;
import models.RepositoryResponse;

public class RepositoriesApi {
    private final RestAssuredClient restAssuredClient = new RestAssuredClient();

    /**
     * Creates a repository and maps the response to {@link RepositoryResponse}.
     *
     * @param name Repository name
     * @param description Repository description
     * @param isPrivate Whether the repository is private
     * @return Created repository response model
     */
    public RepositoryResponse createRepository(String name, String description, boolean isPrivate) {
        CreateRepoRequest request = new CreateRepoRequest(name, description, isPrivate);
        return createRepository(request, 201).as(RepositoryResponse.class);
    }

    /**
     * Generic create repository request.
     *
     * @param payload Request payload
     * @param statusCode Expected status code
     * @return HTTP response
     */
    public Response createRepository(Object payload, int statusCode) {
        return restAssuredClient.post(GitHubEndpoints.userRepos(), payload, statusCode);
    }

    /**
     * Creates a repository with a custom token and maps the response to {@link RepositoryResponse}.
     *
     * @param payload Request payload
     * @param token Token to use for authorization
     * @return Created repository response model
     */
    public RepositoryResponse createRepositoryWithToken(CreateRepoRequest payload, String token) {
        return createRepositoryWithToken(payload, 201, token).as(RepositoryResponse.class);
    }

    /**
     * Generic create repository request with custom token.
     *
     * @param payload Request payload
     * @param statusCode Expected status code
     * @param token Token to use for authorization
     * @return HTTP response
     */
    public Response createRepositoryWithToken(Object payload, int statusCode, String token) {
        return restAssuredClient.postWithToken(GitHubEndpoints.userRepos(), payload, statusCode, token);
    }
}