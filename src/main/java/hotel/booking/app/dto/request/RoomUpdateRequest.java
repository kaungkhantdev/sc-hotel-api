package hotel.booking.app.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RoomUpdateRequest {
    private Long hotelId;
    private Long roomTypeId;
    private Float pricePerNight;
    private String coverImage;
    private List<String> additionalPhotos;
    private String description;
    private Long capacity;
    private Boolean availability;

}
