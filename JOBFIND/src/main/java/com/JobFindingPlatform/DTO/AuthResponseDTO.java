package com.JobFindingPlatform.DTO;

public class AuthResponseDTO {

    private String token;
    private String message;

    // Default constructor
    public AuthResponseDTO() {}

    // Parameterized constructor
    public AuthResponseDTO(String token, String message) {
        this.token = token;
        this.message = message;
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // Optional: For debugging/logging
    @Override
    public String toString() {
        return "AuthResponseDTO{" +
                "token='" + token + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}

