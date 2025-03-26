package hotel.booking.app.repository;

import hotel.booking.app.model.HotelFacility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelFacilityRepository extends JpaRepository<HotelFacility, Long> {
    void deleteByHotelId(long hotelId);
}
