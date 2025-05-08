package hotel.booking.app.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class HotelUpdateRequest {
    private String name;
    private String email;

    private String description;
    private String address;

    private String city;
    private String state;

    private String country;
    private String contactNumber;

    private List<Long> facilityIds;
}
