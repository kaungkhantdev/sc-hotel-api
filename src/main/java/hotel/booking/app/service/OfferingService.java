package hotel.booking.app.service;

import hotel.booking.app.dto.request.OfferingRequest;
import hotel.booking.app.dto.response.OfferingResponse;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Offering;
import hotel.booking.app.repository.OfferingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class OfferingService {
    @Autowired
    private OfferingRepository offeringRepository;

    @Autowired
    private HotelService hotelService;

    public Offering buildOffering(OfferingRequest request) {
        // hotel
        Hotel hotel = hotelService.checkExitHotel(request.getHotelId());

        Offering offering = new Offering();
        offering.setName(request.getName());
        offering.setDescription(request.getDescription());
        offering.setHotel(hotel);
        return offering;
    }

    public Offering updateOffering(Offering offering, OfferingRequest request) {
        // hotel
        Hotel hotel = hotelService.checkExitHotel(request.getHotelId());

        offering.setName(request.getName());
        offering.setDescription(request.getDescription());
        offering.setHotel(hotel);
        return offering;
    }

    public OfferingResponse create(OfferingRequest request) {
        Offering offering = buildOffering(request);
        Offering saved = offeringRepository.save(offering);
        return new OfferingResponse(saved);
    }

    public Offering checkExitOffering(Long id) {
        return offeringRepository.findById(id)
                .orElseThrow(() -> new Error("Amenity not found with id: " + id));
    }

    public OfferingResponse update(Long id, OfferingRequest request) {
        Offering offering = checkExitOffering(id);
        Offering updated = updateOffering(offering, request);
        return new OfferingResponse(updated);
    }

    public OfferingResponse getById(Long id) {
        return offeringRepository.findById(id)
                .map(OfferingResponse::new)
                .orElseThrow(() -> new Error("Amenity not found with id: " + id));
    }

    public Page<OfferingResponse> getAll(Pageable pageable) {
        return offeringRepository.findAll(pageable).map(OfferingResponse::new);
    }
}
