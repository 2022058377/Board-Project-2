package com.example.registrationweb.controller;

import com.example.registrationweb.model.entity.UserEntity;
import com.example.registrationweb.model.registration.Registration;
import com.example.registrationweb.model.registration.RegistrationPostRequestBody;
import com.example.registrationweb.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/registrations")
public class RegistrationController {

    @Autowired private RegistrationService registrationService;

    @GetMapping
    public ResponseEntity<List<Registration>> getRegistrations(
            Authentication authentication
    ) {

        var registrations = registrationService.getRegistrationsByCurrentUser(
                (UserEntity) authentication.getPrincipal()
        );

        return ResponseEntity.ok(registrations);
    }

    @GetMapping("/{registrationId}")
    public ResponseEntity<Registration> getRegistrationById
            (@PathVariable Long registrationId,
             Authentication authentication) {

        var registration = registrationService.getRegistrationById(
                registrationId, (UserEntity) authentication.getPrincipal());

        return ResponseEntity.ok(registration);
    }

    @PostMapping
    public ResponseEntity<Registration> createRegistration(
            @Valid @RequestBody RegistrationPostRequestBody body,
            Authentication authentication
    ) {

        var registration = registrationService.createRegistration(
                body, (UserEntity) authentication.getPrincipal());

        return ResponseEntity.ok(registration);
    }

    @DeleteMapping("/{registrationId}")
    public ResponseEntity<Void> deleteRegistrationById
            (@PathVariable Long registrationId,
             Authentication authentication) {

        registrationService.deleteRegistrationById(
                registrationId, (UserEntity) authentication.getPrincipal());

        return ResponseEntity.noContent().build();
    }
}
