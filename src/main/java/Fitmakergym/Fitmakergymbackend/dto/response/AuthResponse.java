package Fitmakergym.Fitmakergymbackend.dto.response;

public class AuthResponse {

    private String message;
    private String role;
    private String name;
    private String email;
    private String phone;
    private String profileImage;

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
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }
}