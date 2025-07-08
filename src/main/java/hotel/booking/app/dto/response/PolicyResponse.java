package hotel.booking.app.dto.response;

import hotel.booking.app.model.Policy;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PolicyResponse {
    private Long id;
    private String key;
    private String value;
    private String keyIcon;
    private Long hotelId;
    private String hotelName;

    public PolicyResponse(Policy policy) {
        this.id = policy.getId();
        this.key = policy.getKey();
        this.value = policy.getValue();
        this.keyIcon = policy.getKeyIcon();
        this.hotelId = policy.getHotel().getId();
        this.hotelName = policy.getHotel().getName();
    }
}
