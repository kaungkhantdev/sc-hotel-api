package hotel.booking.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReviewRequest {
    private String comment;

    @NotBlank(message = "Rate value is required, 1 to 10")
    private Integer rate;

    @NotNull(message = "Hotel id is not null")
    private Long hotelId;

    @NotNull(message = "Hotel id is not null")
    private Long roomId;
}
