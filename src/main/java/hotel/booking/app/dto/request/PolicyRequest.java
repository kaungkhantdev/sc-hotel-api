package hotel.booking.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PolicyRequest {
    @NotBlank(message = "Policy key is required")
    private String policyKey;

    @NotBlank(message = "Policy value is required")
    private String policyValue;

    private String icon;

    @NotNull(message = "Hotel id is not null")
    private Long hotelId;
}
