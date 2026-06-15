package Backend.ResourceBookingSystem_Backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Backend.ResourceBookingSystem_Backend.service.JwtService;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    JwtService jwtService;

    @GetMapping("/token")
    public String generateToken(
            @RequestParam String username,
            @RequestParam String role) {

        return jwtService.generateJWT(username, role);
    }
}