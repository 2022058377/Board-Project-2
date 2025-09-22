package com.example.registrationweb.service;

import com.example.registrationweb.exception.sessionspeaker.SessionSpeakerNotFoundException;
import com.example.registrationweb.model.entity.SessionSpeakerEntity;
import com.example.registrationweb.model.sessionspeaker.SessionSpeaker;
import com.example.registrationweb.model.sessionspeaker.SessionSpeakerPatchRequestBody;
import com.example.registrationweb.model.sessionspeaker.SessionSpeakerPostRequestBody;
import com.example.registrationweb.repository.SessionSpeakerEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class SessionSpeakerService {

    @Autowired
    private SessionSpeakerEntityRepository sessionSpeakerEntityRepository;

    public List<SessionSpeaker> getSessionSpeakers() {

        var sessionSpeakerEntities = sessionSpeakerEntityRepository.findAll();

        return sessionSpeakerEntities.stream().map(SessionSpeaker::from).toList();
    }

    public SessionSpeakerEntity getSessionSpeakerEntityBySpeakerId(Long speakerId) {

        return sessionSpeakerEntityRepository
                .findById(speakerId)
                .orElseThrow(() -> {
                    return new SessionSpeakerNotFoundException((speakerId));
                });
    }

    public SessionSpeaker getSessionSpeakerById(Long speakerId) {

        var sessionSpeakerEntity = getSessionSpeakerEntityBySpeakerId(speakerId);

        return SessionSpeaker.from(sessionSpeakerEntity);
    }

    public SessionSpeaker createSessionSpeaker(SessionSpeakerPostRequestBody body) {

        var sessionSpeakerEntity =
                SessionSpeakerEntity.of(
                        body.company(),
                        body.name(),
                        body.description()
                );

        return SessionSpeaker.from(sessionSpeakerEntityRepository.save(sessionSpeakerEntity));
    }

    public SessionSpeaker updateSessionSpeakerById(Long speakerId, SessionSpeakerPatchRequestBody body) {

        var sessionSpeakerEntity = getSessionSpeakerEntityBySpeakerId(speakerId);

        if(!ObjectUtils.isEmpty(body.company())) {
            sessionSpeakerEntity.setCompany(body.company());
        }

        if(!ObjectUtils.isEmpty(body.name())) {
            sessionSpeakerEntity.setName(body.name());
        }

        if(!ObjectUtils.isEmpty(body.description())) {
            sessionSpeakerEntity.setDescription(body.description());
        }

        return SessionSpeaker.from(sessionSpeakerEntityRepository.save(sessionSpeakerEntity));
    }

    public void deleteSessionSpeakerById(Long speakerId) {
        var  sessionSpeakerEntity = getSessionSpeakerEntityBySpeakerId(speakerId);
        sessionSpeakerEntityRepository.delete(sessionSpeakerEntity);
    }
}