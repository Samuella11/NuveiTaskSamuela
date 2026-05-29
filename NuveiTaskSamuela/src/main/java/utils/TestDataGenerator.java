package utils;

import java.util.UUID;

public class TestDataGenerator {
    public static String uniqueRepoName() {
        return "api-test-" + UUID.randomUUID();
    }
}