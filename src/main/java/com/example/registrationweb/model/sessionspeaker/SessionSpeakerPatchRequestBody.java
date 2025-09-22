package com.example.registrationweb.model.sessionspeaker;

public record SessionSpeakerPatchRequestBody(
        String company,
        String name,
        String description
) {
}
