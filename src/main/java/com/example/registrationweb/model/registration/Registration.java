package com.example.registrationweb.model.registration;

import com.example.registrationweb.model.crashsession.CrashSession;
import com.example.registrationweb.model.entity.RegistrationEntity;
import com.example.registrationweb.model.user.User;

public record Registration(
        Long registrationId,
        User user,
        CrashSession session
) {

    public static Registration from(RegistrationEntity registrationEntity) {
        return new Registration(
                registrationEntity.getRegistrationId(),
                User.from(registrationEntity.getUser()),
                CrashSession.from(registrationEntity.getSession())
        );
    }
}
