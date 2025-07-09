package hotel.booking.app.service;

import hotel.booking.app.repository.OfferingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OfferingService {
    @Autowired
    private OfferingRepository offeringRepository;

    @Autowired
    private HotelService hotelService;
}
