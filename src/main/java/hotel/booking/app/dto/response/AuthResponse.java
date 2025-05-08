package hotel.booking.app.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthResponse {
    private String access_token;

    public AuthResponse(String access_token) {
        this.access_token = access_token;
    }
}