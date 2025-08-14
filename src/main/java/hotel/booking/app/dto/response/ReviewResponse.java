package hotel.booking.app.dto.response;

import hotel.booking.app.model.Review;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReviewResponse {
    private Long id;
    private String comment;
    private Integer rate;
    private Long hotelId;
    private String hotelName;

    public ReviewResponse(Review review) {
        this.id = review.getId();
        this.comment = review.getComment();
        this.rate = review.getRate();
        this.hotelId = review.getHotel().getId();
        this.hotelName = review.getHotel().getName();
    }
}
