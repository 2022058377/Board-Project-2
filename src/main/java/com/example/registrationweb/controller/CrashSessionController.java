package com.example.registrationweb.controller;

import com.example.registrationweb.model.crashsession.CrashSession;
import com.example.registrationweb.model.crashsession.CrashSessionPatchRequestBody;
import com.example.registrationweb.model.crashsession.CrashSessionPostRequestBody;
import com.example.registrationweb.service.CrashSessionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/crash-sessions")
public class CrashSessionController {

    @Autowired private CrashSessionService crashSessionService;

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
    public ResponseEntity<CrashSession> createCrashSessionS(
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
}
