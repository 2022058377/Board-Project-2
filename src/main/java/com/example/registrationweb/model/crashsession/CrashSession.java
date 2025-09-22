package com.example.registrationweb.model.crashsession;

import com.example.registrationweb.model.entity.CrashSessionEntity;
import com.example.registrationweb.model.sessionspeaker.SessionSpeaker;

import java.time.ZonedDateTime;

public record CrashSession(
        Long sessionId,
        String title,
        String body,
        CrashSessionCategory category,
        ZonedDateTime dateTime,
        SessionSpeaker speaker
) {

    public static CrashSession from(CrashSessionEntity entity) {
        return new CrashSession(
                entity.getSessionId(),
                entity.getTitle(),
                entity.getBody(),
                entity.getCategory(),
                entity.getDateTime(),
                SessionSpeaker.from(entity.getSpeaker())
        );
    }
}
