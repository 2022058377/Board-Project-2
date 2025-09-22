package com.example.registrationweb.exception.sessionspeaker;

import com.example.registrationweb.exception.ClientErrorException;
import org.springframework.http.HttpStatus;

public class SessionSpeakerNotFoundException extends ClientErrorException {

    public SessionSpeakerNotFoundException() {
        super(HttpStatus.NOT_FOUND, "Session Speaker not found");
    }

    public SessionSpeakerNotFoundException(Long speakerId) {
        super(HttpStatus.NOT_FOUND, "Session Speaker with speakerId " + speakerId + " not found");
    }
}
