package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorDetail {
    private String field;
    private String message;

    public String getField() {
        return field;
    }

    public String getMessage() {
        return message;
    }
}

