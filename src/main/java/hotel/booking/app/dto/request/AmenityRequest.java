package hotel.booking.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AmenityRequest {
    @NotBlank(message = "Amenity name is required")
    private String name;

    private String description;

    private String icon;

    private Boolean isFree;

    @NotNull(message = "Hotel id is not null")
    private Long hotelId;
}
