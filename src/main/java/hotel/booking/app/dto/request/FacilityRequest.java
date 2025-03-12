package hotel.booking.app.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacilityRequest {
    @NotBlank(message = "Facility name is required")
    @Max(255)
    private String name;

    private String description;
}
