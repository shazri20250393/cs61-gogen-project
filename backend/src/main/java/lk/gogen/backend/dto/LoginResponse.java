package lk.gogen.backend.dto;

public record LoginResponse(String token, String userId, String fullName, String role) {
}
