package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorResponse {
    private String message;
    private String status;
    private List<ErrorDetail> errors;

    public String getMessage() {
        return message;
    }

    public String getStatus() {
        return status;
    }

    public List<ErrorDetail> getErrors() {
        return errors;
    }
}