package com.example.registrationweb.model.registration;

import jakarta.validation.constraints.NotNull;

public record RegistrationPostRequestBody(
        @NotNull Long sessionId
) {
}
