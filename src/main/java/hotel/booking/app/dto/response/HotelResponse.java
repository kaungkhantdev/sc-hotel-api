package hotel.booking.app.dto.response;

import hotel.booking.app.model.Amenity;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Room;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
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
    private List<RoomResponse> rooms;
    private List<AmenityResponse> amenities;
    private List<PolicyResponse> policies;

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
        this.rooms = Optional.ofNullable(hotel.getRooms())
                .orElse(Collections.emptyList())
                .stream()
                .map(RoomResponse::new)
                .collect(Collectors.toList());
        this.amenities = Optional.ofNullable(hotel.getAmenities())
                .orElse(Collections.emptyList())
                .stream()
                .map(AmenityResponse::new)
                .collect(Collectors.toList());
        this.policies = Optional.ofNullable(hotel.getPolicies())
                .orElse(Collections.emptyList())
                .stream()
                .map(PolicyResponse::new)
                .collect(Collectors.toList());
    }
}
