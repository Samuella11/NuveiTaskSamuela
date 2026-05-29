# GitHub API Tests

## What this project tests

The current tests cover:
- Create a public repository
- Create a private repository
- Create with invalid token (`401`)
- Create without name (`422`)
- Create duplicate repository (`422`)
- Create with limited token (`404` for hidden/insufficient scope scenario)

## Tech stack

- Java 17
- Maven
- TestNG
- Rest Assured
- Jackson
- Allure TestNG

## Project structure

- `src/main/java/api` - API client classes
- `src/main/java/models` - request/response models
- `src/main/java/config` - config loader
- `src/test/java/tests` - TestNG tests
- `src/test/resources/config.properties` - test configuration

## Configuration

Update `src/test/resources/config.properties` with your values:

```ini
base.url=https://api.github.com
token=YOUR_MAIN_GITHUB_TOKEN
github.username=YOUR_GITHUB_USERNAME
limited.token=YOUR_LIMITED_SCOPE_TOKEN
```

Notes:
- `token` should allow repository creation.
- `limited.token` should be valid but without repo creation scope (used for negative test).

## Run tests

From project root:

```bash
mvn test
```

Or run `RepositoryTests` directly from IntelliJ.