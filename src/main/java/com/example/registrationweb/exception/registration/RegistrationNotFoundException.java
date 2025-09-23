package com.example.registrationweb.exception.registration;

import com.example.registrationweb.exception.ClientErrorException;
import com.example.registrationweb.model.entity.UserEntity;
import org.springframework.http.HttpStatus;

public class RegistrationNotFoundException extends ClientErrorException {

    public RegistrationNotFoundException() {
        super(HttpStatus.NOT_FOUND, "Registration not found");
    }

    public RegistrationNotFoundException(Long registrationId, UserEntity userEntity) {
        super(HttpStatus.NOT_FOUND,
                "Registration with registrationId "
                        + registrationId
                        + " and name "
                        + userEntity.getName()
                        + " not found");
    }
}
