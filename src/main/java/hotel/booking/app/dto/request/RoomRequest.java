package hotel.booking.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RoomRequest {
    @NotNull(message = "Hotel id is required")
    private Long hotelId;

    @NotNull(message = "Room type id is required")
    private Long roomTypeId;

    @NotNull(message = "PricePerNight is required")
    private Float pricePerNight;

    @NotBlank(message = "Cover image is required")
    private String coverImage;

    @NotEmpty(message = "Additional photos are required")
    private List<String> additionalPhotos;

    private String description;

    @NotNull(message = "Capacity is required")
    private Long capacity;

    @NotNull(message = "Availability must be specified")
    private Boolean availability;

}
