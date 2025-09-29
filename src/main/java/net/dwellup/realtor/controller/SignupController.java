package net.dwellup.realtor.controller;

import lombok.RequiredArgsConstructor;
import net.dwellup.realtor.dto.SignupRequestDTO;
import net.dwellup.realtor.service.SignupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/signup")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class SignupController {

    private final SignupService signupService;

    @PostMapping
    public ResponseEntity<String> signup(@RequestBody SignupRequestDTO request) {
        try {

            signupService.registerUserWithNid(
                    request.getNid(),
                    request.getName(),
                    request.getPassword(),
                    request.getUserType()
            );
            return ResponseEntity.ok("User registered successfully.");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Error: " + ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error occurred.");
        }
    }
}
