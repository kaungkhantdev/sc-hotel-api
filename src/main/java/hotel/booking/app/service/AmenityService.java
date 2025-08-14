package hotel.booking.app.service;

import hotel.booking.app.dto.request.AmenityRequest;
import hotel.booking.app.dto.response.AmenityResponse;
import hotel.booking.app.model.Amenity;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.repository.AmenityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AmenityService {
    @Autowired
    private AmenityRepository amenityRepository;

    @Autowired
    private HotelService hotelService;

    public Amenity buildAmenity(AmenityRequest request) {
        // hotel
        Hotel hotel = hotelService.checkExitHotel(request.getHotelId());

        Amenity amenity = new Amenity();
        amenity.setName(request.getName());
        amenity.setDescription(request.getDescription());
        amenity.setIsFree(request.getIsFree());
        amenity.setIcon(request.getIcon());
        amenity.setHotel(hotel);

        return amenity;
    }

    public Amenity updateAmenity(Amenity amenity, AmenityRequest request) {
        // hotel
        Hotel hotel = hotelService.checkExitHotel(request.getHotelId());

        amenity.setName(request.getName());
        amenity.setDescription(request.getDescription());
        amenity.setIsFree(request.getIsFree());
        amenity.setIcon(request.getIcon());
        amenity.setHotel(hotel);

        return amenity;
    }

    public AmenityResponse create(AmenityRequest request) {
        Amenity amenity = buildAmenity(request);
        Amenity saved = amenityRepository.save(amenity);
        return new AmenityResponse(saved);
    }

    public AmenityResponse update(Long id, AmenityRequest request) {
        Amenity amenity = checkAmenityById(id);

        Amenity updatedAmenity = updateAmenity(amenity, request);
        Amenity saved = amenityRepository.save(updatedAmenity);
        return new AmenityResponse(saved);
    }

    public Amenity checkAmenityById(Long id) {
        return amenityRepository.findById(id)
                .orElseThrow(() -> new Error("Amenity not found with id: " + id));
    }

    public AmenityResponse getById(Long id) {
        return amenityRepository.findById(id)
                .map(AmenityResponse::new)
                .orElseThrow(() -> new Error("Amenity not found with id: " + id));
    }

    public Page<AmenityResponse> getAll(Pageable pageable) {
        return amenityRepository.findAll(pageable).map(AmenityResponse::new);
    }
}
