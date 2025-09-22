package com.example.registrationweb.exception.registration;

import com.example.registrationweb.exception.ClientErrorException;
import com.example.registrationweb.model.entity.UserEntity;
import org.springframework.http.HttpStatus;

public class RegistrationAlreadyExistsException extends ClientErrorException {

    public RegistrationAlreadyExistsException() {
        super(HttpStatus.CONFLICT, "Registration already exists");
    }

    public RegistrationAlreadyExistsException(Long registrationId, UserEntity userEntity) {
        super(HttpStatus.CONFLICT,
                "Registration with registrationId "
                        + registrationId
                        + " and name "
                        + userEntity.getName()
                        + " already exists");
    }
}
