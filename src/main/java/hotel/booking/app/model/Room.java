package hotel.booking.app.model;

import com.fasterxml.jackson.core.type.TypeReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Entity
@Table(name = "rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column()
    private String type;

    @Column(name = "price_per_night")
    private Float pricePerNight;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column()
    private Long capacity;

    @Column()
    private Boolean availability;

    @Column(columnDefinition = "TEXT", name = "cover_image")
    private String coverImage;

    @Column(columnDefinition = "TEXT", name = "additional_photos")
    private String additionalPhotos;

    @ManyToOne
    @JoinColumn(name = "room_type_id", referencedColumnName = "id")
    private RoomType roomType;

    @ManyToOne
    @JoinColumn(name = "hotel_id", referencedColumnName = "id")
    private Hotel hotel;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Method to get additionalPhotos as a List of Strings (deserialize the JSON string)
    public List<String> getAdditionalPhotos() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(additionalPhotos, new TypeReference<List<String>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>(); // Return an empty list if there's an error
        }
    }

    // Method to set additionalPhotos as a List of Strings (serialize to JSON string)
    public void setAdditionalPhotos(List<String> photos) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            this.additionalPhotos = objectMapper.writeValueAsString(photos);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
