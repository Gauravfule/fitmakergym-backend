package Fitmakergym.Fitmakergymbackend.dto.response;

public class AuthResponse {

    private String message;
    private String role;

    // 🔥 Constructor with 2 parameters
    public AuthResponse(String message, String role) {
        this.message = message;
        this.role = role;
    }

    // 🔹 Getter for message
    public String getMessage() {
        return message;
    }

    // 🔹 Getter for role
    public String getRole() {
        return role;
    }

    // Optional setters (not required but good practice)
    public void setMessage(String message) {
        this.message = message;
    }

    public void setRole(String role) {
        this.role = role;
    }
}