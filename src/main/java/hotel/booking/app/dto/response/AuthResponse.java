package hotel.booking.app.dto.response;

public class AuthResponse {
    private String access_token;

    public AuthResponse(String access_token) {
        this.access_token = access_token;
    }

    public String getToken() { return access_token; }
    public void setToken(String access_token) { this.access_token = access_token; }
}