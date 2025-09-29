package net.dwellup.realtor.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.dwellup.realtor.entity.Nid;
import net.dwellup.realtor.entity.User;
import net.dwellup.realtor.repository.NidRepository;
import net.dwellup.realtor.repository.UserRepository;
import net.dwellup.realtor.service.SignupService;
import net.dwellup.realtor.util.PasswordHasher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SignupServiceImpl implements SignupService {

    private final UserRepository userRepository;
    private final NidRepository nidRepository;

    @Override
    @Transactional
    public void registerUserWithNid(Long nidValue, String name, String password, String userType) {
        if (userRepository.existsByName(name)) {
            throw new IllegalArgumentException("A user with this name already exists.");
        }

        if (nidRepository.existsByNid(nidValue)) {
            throw new IllegalArgumentException("This NID already exists.");
        }

        String hashedPassword = PasswordHasher.hashPassword(password);

        User user = User.builder()
                .name(name)
                .password(hashedPassword)  // Use hashed password here
                .userType(userType != null ? userType : "User") // default fallback
                .build();

        User savedUser = userRepository.save(user);

        Nid nid = Nid.builder()
                .nid(nidValue)
                .userId(savedUser.getUserId())
                .build();

        nidRepository.save(nid);
    }
}
