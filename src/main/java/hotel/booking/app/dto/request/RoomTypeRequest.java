package hotel.booking.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomTypeRequest {
    @NotBlank(message = "Room type name is required")
    private String name;

    private String description;
}
