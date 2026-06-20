package com.example.jwt.Controller;


import com.example.jwt.DTo.AuthRequest;
import com.example.jwt.Entity.UserTest;
import com.example.jwt.Sercive.JwtService;
import com.example.jwt.Sercive.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    JwtService jwtService;

    @Autowired
    AuthenticationManager authenticationManager;

    /**
     * this end point is used store user details during signup
     * @param userTest
     * @return
     */
    @PostMapping("/user/save")
    public Object test(@RequestBody UserTest userTest) {
        return userService.saveuserdata(userTest);
    }

    /**
     * receives username and password validates those.
     * on succesfull validation generates token and returns it.
     * @param authRequest
     * @return
     */
    @PostMapping("/authtoken/Generation")
    public Object authgeneration(@RequestBody AuthRequest authRequest) {
        Authentication a = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getName(), authRequest.getPassword()));
        if (a.isAuthenticated()) {
            return jwtService.generateToken(authRequest.getName());
        }
        return "Not Authenticated";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public ResponseEntity<String> validateAdmin() {
        return ResponseEntity.status(HttpStatus.OK).body("Admin Validation done");
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user")
    public ResponseEntity<String> validateUser() {
        return ResponseEntity.status(HttpStatus.OK).body("User validation done");
    }
}
