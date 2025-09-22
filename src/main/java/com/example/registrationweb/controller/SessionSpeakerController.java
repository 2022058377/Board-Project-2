package com.example.registrationweb.controller;

import com.example.registrationweb.model.sessionspeaker.SessionSpeaker;
import com.example.registrationweb.model.sessionspeaker.SessionSpeakerPatchRequestBody;
import com.example.registrationweb.model.sessionspeaker.SessionSpeakerPostRequestBody;
import com.example.registrationweb.service.SessionSpeakerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/session-speakers")
public class SessionSpeakerController {

    @Autowired private SessionSpeakerService sessionSpeakerService;

    @GetMapping
    public ResponseEntity<List<SessionSpeaker>> getSessionSpeakers() {

        var sessionSpeakers = sessionSpeakerService.getSessionSpeakers();

        return ResponseEntity.ok(sessionSpeakers);
    }

    @GetMapping("/{speakerId}")
    public ResponseEntity<SessionSpeaker> getSessionSpeakerById
            (@PathVariable Long speakerId) {

        var sessionSpeaker = sessionSpeakerService.getSessionSpeakerById(speakerId);

        return ResponseEntity.ok(sessionSpeaker);
    }

    @PostMapping
    public ResponseEntity<SessionSpeaker> createSessionSpeaker(
            @Valid @RequestBody SessionSpeakerPostRequestBody body
    ) {

        var sessionSpeaker = sessionSpeakerService.createSessionSpeaker(body);

        return ResponseEntity.ok(sessionSpeaker);
    }

    @PatchMapping("/{speakerId}")
    public ResponseEntity<SessionSpeaker> updateSessionSpeakerById(
            @PathVariable Long speakerId,
            @RequestBody SessionSpeakerPatchRequestBody body) {

        var sessionSpeaker = sessionSpeakerService.updateSessionSpeakerById(speakerId, body);

        return ResponseEntity.ok(sessionSpeaker);
    }

    @DeleteMapping("/{speakerId}")
    public ResponseEntity<Void> deleteSessionSpeakerById
            (@PathVariable Long speakerId) {

        sessionSpeakerService.deleteSessionSpeakerById(speakerId);

        return ResponseEntity.noContent().build();
    }
}
