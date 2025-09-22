package com.example.registrationweb.controller;

import com.example.registrationweb.model.user.User;
import com.example.registrationweb.model.user.UserAuthenticationResponse;
import com.example.registrationweb.model.user.UserLoginRequestBody;
import com.example.registrationweb.model.user.UserSignUpRequestBody;
import com.example.registrationweb.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired private UserService userService;

    @PostMapping
    public ResponseEntity<User> singUp(
            @Valid @RequestBody UserSignUpRequestBody body
    ) {

        var user = userService.signUp(body);

        return ResponseEntity.ok(user);
    }

    @PostMapping("/authenticate")
    public ResponseEntity<UserAuthenticationResponse> authenticate(
        @Valid  @RequestBody UserLoginRequestBody body
    ) {

        var response = userService.authenticate(body);

        return ResponseEntity.ok(response);
    }
}
