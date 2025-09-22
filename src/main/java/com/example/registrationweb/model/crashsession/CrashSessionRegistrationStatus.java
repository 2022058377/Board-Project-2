package com.example.registrationweb.model.crashsession;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CrashSessionRegistrationStatus(
        Long sessionId,
        Boolean isRegistered,
        Long registrationId
) {
}
