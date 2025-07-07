package hotel.booking.app.dto.response;

import hotel.booking.app.model.Amenity;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Room;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class HotelResponse {
    private long id;
    private String name;
    private String email;
    private String description;
    private String address;
    private String city;
    private String state;
    private String country;
    private String contactNumber;
    private List<AmenityResponse> hotelAmenities;
    private List<Room> rooms;

    public HotelResponse(Hotel hotel) {
        this.id = hotel.getId();
        this.name = hotel.getName();
        this.email = hotel.getEmail();
        this.description = hotel.getDescription();
        this.address = hotel.getAddress();
        this.city = hotel.getCity();
        this.state = hotel.getState();
        this.country = hotel.getCountry();
        this.contactNumber = hotel.getContactNumber();
        this.hotelAmenities = hotel.getHotelAmenities().stream()
                .map(AmenityResponse::new)
                .collect(Collectors.toList());
        this.rooms = hotel.getRooms();
    }
}
