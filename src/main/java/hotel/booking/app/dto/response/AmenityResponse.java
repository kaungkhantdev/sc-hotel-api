package hotel.booking.app.dto.response;

import hotel.booking.app.model.Amenity;
import hotel.booking.app.model.Hotel;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class AmenityResponse {
    private Long id;
    private String name;
    private String description;
    private String icon;
    private Boolean isFree;
    private Long hotelId;
    private String hotelName;

    public AmenityResponse(Amenity amenity) {
        this.id = amenity.getId();
        this.name = amenity.getName();
        this.description = amenity.getDescription();
        this.isFree = amenity.getIsFree();
        this.icon = amenity.getIcon();
        this.hotelId = amenity.getHotel().getId();
        this.hotelName = amenity.getHotel().getName();
    }
}
