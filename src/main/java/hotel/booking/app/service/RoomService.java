package hotel.booking.app.service;

import hotel.booking.app.model.Hotel;
import hotel.booking.app.model.Room;
import hotel.booking.app.repository.HotelRepository;
import hotel.booking.app.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoomService {
    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private HotelRepository hotelRepository;

    private Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new Error("Hotel not found with id: " + id));
    }

//    public Room buildRoomFromRequest() {
//
//    }
}
