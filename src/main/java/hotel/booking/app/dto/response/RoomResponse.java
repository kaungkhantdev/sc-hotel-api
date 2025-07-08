package hotel.booking.app.dto.response;

import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Room;
import hotel.booking.app.model.RoomType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RoomResponse {
    private Long id;
    private Float pricePerNight;
    private String description;
    private Long quantity;
    private Boolean availability;
    private Long roomTypeId;
    private String roomTypeName;
    private Long hotelId;
    private String hotelName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public RoomResponse(Room room) {
        this.id = room.getId();
        this.pricePerNight = room.getPricePerNight();
        this.description = room.getDescription();
        this.availability = room.getAvailability();
        this.quantity = room.getQuantity();

        RoomType roomType = room.getRoomType();
        if (roomType != null) {
            this.roomTypeId = roomType.getId();
            this.roomTypeName = roomType.getName();
        }

        Hotel hotel = room.getHotel();
        if (hotel != null) {
            this.hotelId = hotel.getId();
            this.hotelName = hotel.getName();
        }

        this.createdAt = room.getCreatedAt();
        this.updatedAt = room.getUpdatedAt();
    }
}
