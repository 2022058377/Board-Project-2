package com.example.registrationweb.controller;

import com.example.registrationweb.model.crashsession.CrashSession;
import com.example.registrationweb.model.crashsession.CrashSessionPatchRequestBody;
import com.example.registrationweb.model.crashsession.CrashSessionPostRequestBody;
import com.example.registrationweb.model.crashsession.CrashSessionRegistrationStatus;
import com.example.registrationweb.model.entity.UserEntity;
import com.example.registrationweb.service.CrashSessionService;
import com.example.registrationweb.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/crash-sessions")
public class CrashSessionController {

    @Autowired
    private CrashSessionService crashSessionService;

    @Autowired
    private RegistrationService registrationService;

    @GetMapping
    public ResponseEntity<List<CrashSession>> getCrashSessions() {

        var crashSessions = crashSessionService.getCrashSessions();

        return ResponseEntity.ok(crashSessions);
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<CrashSession> getCrashSessionById
            (@PathVariable Long sessionId) {

        var crashSession = crashSessionService.getCrashSessionById(sessionId);

        return ResponseEntity.ok(crashSession);
    }

    @PostMapping
    public ResponseEntity<CrashSession> createCrashSession(
            @Valid @RequestBody CrashSessionPostRequestBody body
    ) {

        var crashSession = crashSessionService.createSession(body);

        return ResponseEntity.ok(crashSession);
    }

    @PatchMapping("/{sessionId}")
    public ResponseEntity<CrashSession> updateSessionSpeakerById(
            @PathVariable Long sessionId,
            @RequestBody CrashSessionPatchRequestBody body) {

        var crashSession = crashSessionService.updateSession(sessionId, body);

        return ResponseEntity.ok(crashSession);
    }

    @DeleteMapping("/{sessionId}")
    public ResponseEntity<Void> deleteSessionSpeakerById
            (@PathVariable Long sessionId) {

        crashSessionService.deleteSession(sessionId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{sessionId}/registration-status")
    public ResponseEntity<CrashSessionRegistrationStatus> getCrashSessionRegistrationStatusById
            (@PathVariable Long sessionId,
             Authentication authentication) {

        var registrationStatus =
                registrationService.getCrashSessionRegistrationStatusById(
                        sessionId, (UserEntity) authentication.getPrincipal()
                );

        return ResponseEntity.ok(registrationStatus);
    }
}
