package hotel.booking.app.service;

import hotel.booking.app.dto.request.ReviewRequest;
import hotel.booking.app.dto.response.ReviewResponse;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Review;
import hotel.booking.app.model.Room;
import hotel.booking.app.model.User;
import hotel.booking.app.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private HotelService hotelService;

    @Autowired
    private RoomService roomService;

    public Review buildReview(ReviewRequest request, User user) {
        // hotel
        Hotel hotel = hotelService.checkExitHotel(request.getHotelId());

        // room
        Room room = roomService.checkRoomById(request.getRoomId());

        Review review = new Review();
        review.setComment(request.getComment());
        review.setRate(request.getRate());
        review.setHotel(hotel);
        review.setRoom(room);
        review.setUser(user);

        return review;
    }

    public ReviewResponse create(ReviewRequest request, User user) {
        Review buildReview = buildReview(request, user);
        Review saved = reviewRepository.save(buildReview);
        return new ReviewResponse(saved);
    }
}
