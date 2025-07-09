package hotel.booking.app.dto.response;

import hotel.booking.app.model.RoomType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomTypeResponse {
    private Long id;
    private String name;
    private String description;

    public RoomTypeResponse(RoomType roomType) {
        this.id = roomType.getId();
        this.name = roomType.getName();
        this.description = roomType.getDescription();
    }
}
