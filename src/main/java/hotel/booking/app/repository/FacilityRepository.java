package hotel.booking.app.repository;

import hotel.booking.app.model.Facility;
import hotel.booking.app.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
    Hotel findByName(String name);
}
