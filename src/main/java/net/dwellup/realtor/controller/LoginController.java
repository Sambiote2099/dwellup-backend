package net.dwellup.realtor.controller;

import net.dwellup.realtor.dto.UserDTO;
import net.dwellup.realtor.entity.User;
import net.dwellup.realtor.repository.UserRepository;
import net.dwellup.realtor.util.PasswordHasher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
@CrossOrigin(origins = "http://localhost:3000")
public class LoginController {

    private final UserRepository userRepository;

    @Autowired
    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<UserDTO> login(@RequestBody UserDTO loginRequest) {
        User user = userRepository.findByName(loginRequest.getName());

        if (user != null && PasswordHasher.checkPassword(loginRequest.getPassword(), user.getPassword())) {
            UserDTO userDTO = UserDTO.builder()
                    .userId(user.getUserId())
                    .name(user.getName())
                    .email(user.getEmail())
                    .userType(user.getUserType())
                    .phoneNo(user.getPhoneNo())
                    .doB(user.getDoB())
                    .address(user.getAddress())
                    .about(user.getAbout())
                    .build();

            return ResponseEntity.ok(userDTO);
        } else {
            return ResponseEntity.status(401).body(null);
        }
    }
}
