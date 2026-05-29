package tests;

import api.RepositoriesApi;
import config.ConfigManager;
import io.restassured.response.Response;
import models.CreateRepoRequest;
import models.ErrorResponse;
import models.RepositoryResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestDataGenerator;

public class RepositoryTests extends BaseTest {
    private final RepositoriesApi repositoriesApi = new RepositoriesApi();
    private final String description = "Repository created via API test";

    @Test
    public void test1000_createPublicRepository() {
        String repoName = TestDataGenerator.uniqueRepoName();

        RepositoryResponse createdRepository = repositoriesApi.createRepository(repoName, description, false);
        Assert.assertEquals(createdRepository.getName(), repoName);
        Assert.assertEquals(createdRepository.getFullName(), ConfigManager.getGithubUsername() + "/" + repoName);
        Assert.assertFalse(createdRepository.isPrivate());
        Assert.assertEquals(createdRepository.getDescription(), description);
    }

    @Test
    public void test1001_createPrivateRepository() {
        String repoName = TestDataGenerator.uniqueRepoName();

        RepositoryResponse createdRepository = repositoriesApi.createRepository(repoName, description, true);
        Assert.assertEquals(createdRepository.getName(), repoName);
        Assert.assertEquals(createdRepository.getFullName(), ConfigManager.getGithubUsername() + "/" + repoName);
        Assert.assertTrue(createdRepository.isPrivate());
        Assert.assertEquals(createdRepository.getDescription(), description);
    }

    @Test
    public void test9000_createRepositoryWithInvalidToken() {
        String repoName = TestDataGenerator.uniqueRepoName();
        CreateRepoRequest request = new CreateRepoRequest(repoName, "Invalid token", false);

        Response response = repositoriesApi.createRepositoryWithToken(request, 401, "invalid_token");
        ErrorResponse error = response.as(ErrorResponse.class);
        Assert.assertEquals(error.getMessage(), "Bad credentials");
    }

    @Test
    public void test9001_createsRepositoryWithoutName() {
        CreateRepoRequest request = new CreateRepoRequest(null, "Missing name", false);

        Response response = repositoriesApi.createRepository(request, 422);
        ErrorResponse error = response.as(ErrorResponse.class);
        Assert.assertEquals(error.getMessage(), "New repository name must not be blank");
        Assert.assertEquals(error.getErrors().get(0).getField(), "name");
        Assert.assertEquals(error.getErrors().get(1).getMessage(), "name is too short (minimum is 1 character)");
    }

    @Test
    public void test9002_createRepositoryAlreadyExists() {
        String repoName = TestDataGenerator.uniqueRepoName();
        CreateRepoRequest request = new CreateRepoRequest(repoName, "Duplicate repo", false);

        repositoriesApi.createRepository(request, 201);

        Response response = repositoriesApi.createRepository(request, 422);
        ErrorResponse error = response.as(ErrorResponse.class);
        Assert.assertEquals(error.getMessage(), "Repository creation failed.");
        Assert.assertEquals(error.getErrors().get(0).getMessage(), "name already exists on this account");
        Assert.assertEquals(error.getErrors().get(0).getField(), "name");
    }

    @Test
    public void test9003_createRepositoryInsufficientPermissions() {
        String repoName = TestDataGenerator.uniqueRepoName();
        String limitedToken = ConfigManager.getLimitedToken();
        CreateRepoRequest request = new CreateRepoRequest(repoName, "Permission test", false);

        Response response = repositoriesApi.createRepositoryWithToken(request, 404, limitedToken);
        ErrorResponse error = response.as(ErrorResponse.class);
        Assert.assertEquals(error.getMessage(), "Not Found");
    }
}