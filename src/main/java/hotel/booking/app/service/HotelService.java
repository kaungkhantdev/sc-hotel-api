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

    public Hotel createHotel(HotelRequest request) {
        Hotel conflicting = hotelRepository.findByName(request.getName());
        if (conflicting != null) {
            throw new Error("Name has already exited.");
        }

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
        Hotel conflicting = hotelRepository.findByName(request.getName());
        if (conflicting != null) {
            throw new Error("Name has already exited.");
        }

        return hotelRepository.findById(id).map(hotel -> {
            hotel.setName(request.getName());
            hotel.setEmail(request.getEmail());
            hotel.setDescription(request.getDescription());
            hotel.setAddress(request.getAddress());
            hotel.setCity(request.getCity());
            hotel.setState(request.getState());
            hotel.setCountry(request.getCountry());
            hotel.setContactNumber(request.getContactNumber());
            return hotelRepository.save(hotel);
        }).orElse(null);
    }

    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }

    public Page<Hotel> getAllHotels(Pageable pageable) {
        return hotelRepository.findAll(pageable);
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id).orElse(null);
    }
}
