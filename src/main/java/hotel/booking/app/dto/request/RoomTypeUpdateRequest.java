package hotel.booking.app.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomTypeUpdateRequest {
    private String name;

    private String description;
}
