package hotel.booking.app.dto.response;

import hotel.booking.app.model.Offering;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OfferingResponse {
    private Long id;
    private String name;
    private String description;

    public OfferingResponse(Offering offering) {
        this.id = offering.getId();
        this.name = offering.getName();
        this.description = offering.getDescription();
    }
}
