package com.example.registrationweb.exception.user;

import com.example.registrationweb.exception.ClientErrorException;
import org.springframework.http.HttpStatus;

public class UserAlreadyExistsException extends ClientErrorException {

    public UserAlreadyExistsException() {
        super(HttpStatus.CONFLICT, "User already exists");
    }

    public UserAlreadyExistsException(String username) {
        super(HttpStatus.NOT_FOUND, "User with username " + username + " already exists");
    }
}
