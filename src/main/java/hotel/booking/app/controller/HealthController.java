package hotel.booking.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    // Health check route
    @GetMapping("/health")
    public String healthCheck() {
        return "OK"; // Respond with "OK" to indicate health
    }
}
