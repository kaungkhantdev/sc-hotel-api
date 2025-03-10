package hotel.booking.app.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HotelRequest {
    @NotBlank(message = "Hotel name is required")
    private String name;

    @Email(message = "Invalid email format")
    private String email;

    private String description;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "City is required")
    private String city;

    private String state;

    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "Contact number is required")
    private String contactNumber;
}
