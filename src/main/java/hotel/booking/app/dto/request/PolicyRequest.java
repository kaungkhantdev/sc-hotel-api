package hotel.booking.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PolicyRequest {
    @NotBlank(message = "Amenity key is required")
    private String key;

    @NotBlank(message = "Amenity value is required")
    private String value;

    private String keyIcon;

    @NotNull(message = "Hotel id is not null")
    private Long hotelId;
}
