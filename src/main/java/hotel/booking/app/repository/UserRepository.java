package hotel.booking.app.repository;

import hotel.booking.app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUserName(String userName);
    User findByEmail(String email);
    boolean existsByEmail(String email);
}
