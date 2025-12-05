package kz.baizhik.spring.authapp.service.impl;

import kz.baizhik.spring.authapp.entites.User;
import kz.baizhik.spring.authapp.repsitories.UserRepository;
import kz.baizhik.spring.authapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email is already exist!");
        }
        return userRepository.save(user);
    }

//    @Override
//    public User exist(String email) {
//        return userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//    }

    @Override
    public User login(String email, String password) {
       User user = userRepository.findByEmail(email)
               .orElseThrow(()-> new RuntimeException("User not found"));
       if (!passwordEncoder.matches(password, user.getPassword())) {
           throw new RuntimeException("Wrong password!");

       }
       return user;
    }
}
