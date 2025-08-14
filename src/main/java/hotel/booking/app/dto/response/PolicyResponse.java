package hotel.booking.app.dto.response;

import hotel.booking.app.model.Policy;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PolicyResponse {
    private Long id;
    private String policyKey;
    private String policyValue;
    private String icon;
    private Long hotelId;
    private String hotelName;

    public PolicyResponse(Policy policy) {
        this.id = policy.getId();
        this.policyKey = policy.getPolicyKey();
        this.policyValue = policy.getPolicyValue();
        this.icon = policy.getIcon();
        this.hotelId = policy.getHotel().getId();
        this.hotelName = policy.getHotel().getName();
    }
}
