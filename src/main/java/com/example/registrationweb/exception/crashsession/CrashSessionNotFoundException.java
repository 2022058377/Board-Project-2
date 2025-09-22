package com.example.registrationweb.exception.crashsession;

import com.example.registrationweb.exception.ClientErrorException;
import org.springframework.http.HttpStatus;

public class CrashSessionNotFoundException extends ClientErrorException {

    public CrashSessionNotFoundException() {
        super(HttpStatus.NOT_FOUND, "Crash session not found");
    }

    public CrashSessionNotFoundException(Long sessionId) {
        super(HttpStatus.NOT_FOUND, "Crash session with sessionId " + sessionId + " not found");
    }
}
