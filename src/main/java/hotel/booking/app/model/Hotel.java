package hotel.booking.app.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString()
@NoArgsConstructor
@Entity()
@Table(name = "hotels")
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column()
    private String email;

    @Column()
    private String description;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column()
    private String city;

    @Column()
    private String state;

    @Column()
    private String country;

    @Column(name = "contact_number")
    private String contactNumber;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "hotel", fetch = FetchType.LAZY)
    private List<Room> rooms;

    @OneToMany(mappedBy = "hotel", fetch = FetchType.LAZY)
    private List<Amenity> amenities;

    @OneToMany(mappedBy = "hotel", fetch = FetchType.LAZY)
    private List<Policy> policies;

    @OneToMany(mappedBy = "hotel", fetch = FetchType.LAZY)
    private List<Offering> offerings;

    @OneToMany(mappedBy = "hotel", fetch = FetchType.LAZY)
    private List<Review> reviews;
}
