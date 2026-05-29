package models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateRepoRequest {
    private String name;
    private String description;

    @JsonProperty("private")
    private boolean isPrivate;

    public CreateRepoRequest(String name, String description, boolean isPrivate) {
        this.name = name;
        this.description = description;
        this.isPrivate = isPrivate;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isPrivate() {
        return isPrivate;
    }

}