package com.example.registrationweb.service;

import com.example.registrationweb.exception.crashsession.CrashSessionNotFoundException;
import com.example.registrationweb.model.crashsession.CrashSession;
import com.example.registrationweb.model.crashsession.CrashSessionPatchRequestBody;
import com.example.registrationweb.model.crashsession.CrashSessionPostRequestBody;
import com.example.registrationweb.model.entity.CrashSessionEntity;
import com.example.registrationweb.repository.CrashSessionEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class CrashSessionService {

    @Autowired private CrashSessionEntityRepository crashSessionEntityRepository;

    @Autowired private SessionSpeakerService sessionSpeakerService;

    public List<CrashSession> getCrashSessions() {
        return crashSessionEntityRepository.findAll().stream()
                .map(CrashSession::from)
                .toList();
    }

    public CrashSession getCrashSessionById(Long sessionId) {

        var crashSessionEntity = getCrashSessionEntityById(sessionId);
        return CrashSession.from(crashSessionEntity);
    }

    public CrashSession createSession(CrashSessionPostRequestBody body) {
        var sessionSpeakerEntity = sessionSpeakerService
                .getSessionSpeakerEntityBySpeakerId(body.speakerId());

        var crashSessionEntity = CrashSessionEntity.of(
                body.title(),
                body.body(),
                body.category(),
                body.dateTime(),
                sessionSpeakerEntity
        );

        return CrashSession.from(crashSessionEntityRepository.save(crashSessionEntity));
    }

    public CrashSession updateSession(Long sessionId, CrashSessionPatchRequestBody body) {
        var crashSessionEntity = getCrashSessionEntityById(sessionId);

        if(!ObjectUtils.isEmpty(body.title())) {
            crashSessionEntity.setTitle(body.title());
        }

        if(!ObjectUtils.isEmpty(body.body())) {
            crashSessionEntity.setBody(body.body());
        }

        if(!ObjectUtils.isEmpty(body.category())) {
            crashSessionEntity.setCategory(body.category());
        }

        if(!ObjectUtils.isEmpty(body.dateTime())) {
            crashSessionEntity.setDateTime(body.dateTime());
        }

        if(!ObjectUtils.isEmpty(body.speakerId())) {
            var sessionSpeakerEntity = sessionSpeakerService
                    .getSessionSpeakerEntityBySpeakerId(body.speakerId());
            crashSessionEntity.setSpeaker(sessionSpeakerEntity);
        }

        return CrashSession.from(crashSessionEntityRepository.save(crashSessionEntity));
    }

    public void deleteSession(Long sessionId) {

        var crashSessionEntity = getCrashSessionEntityById(sessionId);
        crashSessionEntityRepository.delete(crashSessionEntity);
    }

    private CrashSessionEntity getCrashSessionEntityById(Long sessionId) {

        return crashSessionEntityRepository.findById(sessionId)
                .orElseThrow(() -> new CrashSessionNotFoundException(sessionId));

    }
}
