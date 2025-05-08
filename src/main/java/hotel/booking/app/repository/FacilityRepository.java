package hotel.booking.app.repository;

import hotel.booking.app.model.Facility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
    Facility findByName(String name);
}
