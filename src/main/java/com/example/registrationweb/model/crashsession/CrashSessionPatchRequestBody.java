package com.example.registrationweb.model.crashsession;

import java.time.ZonedDateTime;

public record CrashSessionPatchRequestBody(
        String title,
        String body,
        CrashSessionCategory category,
        ZonedDateTime dateTime,
        Long speakerId
        ) {
}
