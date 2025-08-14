package hotel.booking.app.service;

import hotel.booking.app.dto.request.HotelRequest;
import hotel.booking.app.dto.request.HotelUpdateRequest;
import hotel.booking.app.dto.response.HotelResponse;
import hotel.booking.app.model.Hotel;
import hotel.booking.app.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    // Extracted method to avoid code duplication
    private void checkForExistingHotelName(String name) {
        if (hotelRepository.findByName(name) != null) {
            throw new Error("Hotel with this name already exists.");
        }
    }

    public HotelResponse create(HotelRequest request) {
        checkForExistingHotelName(request.getName());

        Hotel hotel = buildHotelFromRequest(request);

        final Hotel savedHotel = hotelRepository.save(hotel);

        return new HotelResponse(savedHotel);
    }

    private Hotel buildHotelFromRequest(HotelRequest request) {
        Hotel hotel = new Hotel();
        hotel.setName(request.getName());
        hotel.setEmail(request.getEmail());
        hotel.setDescription(request.getDescription());
        hotel.setAddress(request.getAddress());
        hotel.setCity(request.getCity());
        hotel.setState(request.getState());
        hotel.setCountry(request.getCountry());
        hotel.setContactNumber(request.getContactNumber());
        return hotel;
    }


    public HotelResponse update(Long id, HotelUpdateRequest request) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found with ID: " + id));

        updateHotelFields(hotel, request);

        Hotel updated = hotelRepository.save(hotel);
        return new HotelResponse(updated);
    }

    private void updateHotelFields(Hotel hotel, HotelUpdateRequest request) {
        if (request.getName() != null) hotel.setName(request.getName());
        if (request.getEmail() != null) hotel.setEmail(request.getEmail());
        if (request.getDescription() != null) hotel.setDescription(request.getDescription());
        if (request.getAddress() != null) hotel.setAddress(request.getAddress());
        if (request.getCity() != null) hotel.setCity(request.getCity());
        if (request.getState() != null) hotel.setState(request.getState());
        if (request.getCountry() != null) hotel.setCountry(request.getCountry());
        if (request.getContactNumber() != null) hotel.setContactNumber(request.getContactNumber());
    }


    public void delete(Long id) {
        hotelRepository.deleteById(id);
    }

    public Page<HotelResponse> getAll(Pageable pageable) {
        return hotelRepository.findAll(pageable).map(HotelResponse::new);
    }

    public HotelResponse getById(Long id) {
        return hotelRepository.findById(id)
                .map(HotelResponse::new)
                .orElseThrow(() -> new Error("Hotel not found with id: " + id));
    }

    public Hotel checkExitHotel(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new Error("Hotel not found with id: " + id));
    }
}
