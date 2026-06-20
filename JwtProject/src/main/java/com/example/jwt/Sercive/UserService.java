package com.example.jwt.Sercive;


import com.example.jwt.Entity.UserTest;
import com.example.jwt.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    UserRepository userRepository;

    public Object saveuserdata(UserTest userTest) {
        userTest.setPassword(passwordEncoder.encode(userTest.getPassword()));
        userRepository.save(userTest);
        return new ResponseEntity<>("created", HttpStatus.OK);
    }
}
