package hotel.booking.app.service;

import hotel.booking.app.dto.request.HotelRequest;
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

    public Hotel createHotel(HotelRequest request) {
        checkForExistingHotelName(request.getName());

        Hotel hotel = new Hotel();
        hotel.setName(request.getName());
        hotel.setEmail(request.getEmail());
        hotel.setDescription(request.getDescription());
        hotel.setAddress(request.getAddress());
        hotel.setCity(request.getCity());
        hotel.setState(request.getState());
        hotel.setCountry(request.getCountry());
        hotel.setContactNumber(request.getContactNumber());

        return hotelRepository.save(hotel);
    }

    public Hotel updateHotel(Long id, HotelRequest request) {
        checkForExistingHotelName(request.getName());

        return hotelRepository.findById(id)
                .map(hotel -> {
                    hotel.setName(request.getName());
                    hotel.setEmail(request.getEmail());
                    hotel.setDescription(request.getDescription());
                    hotel.setAddress(request.getAddress());
                    hotel.setCity(request.getCity());
                    hotel.setState(request.getState());
                    hotel.setCountry(request.getCountry());
                    hotel.setContactNumber(request.getContactNumber());
                    return hotelRepository.save(hotel);
                }).orElseThrow(() -> new Error("Hotel not found with id: " + id));
    }

    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }

    public Page<Hotel> getAllHotels(Pageable pageable) {
        return hotelRepository.findAll(pageable);
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new Error("Hotel not found with id: " + id));
    }
}
