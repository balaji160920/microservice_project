package cloud_gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

	@GetMapping("/userServiceFallback")
    public String userFallback() {
        return "User Service is temporarily unavailable. Please try later.";
    }

    @GetMapping("/departmentServiceFallback")
    public String departmentFallback() {
        return "Department Service is temporarily unavailable. Please try later.";
    }
}
