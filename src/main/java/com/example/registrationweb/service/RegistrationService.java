package com.example.registrationweb.service;

import com.example.registrationweb.exception.registration.RegistrationAlreadyExistsException;
import com.example.registrationweb.exception.registration.RegistrationNotFoundException;
import com.example.registrationweb.model.crashsession.CrashSessionRegistrationStatus;
import com.example.registrationweb.model.entity.RegistrationEntity;
import com.example.registrationweb.model.entity.UserEntity;
import com.example.registrationweb.model.registration.Registration;
import com.example.registrationweb.model.registration.RegistrationPostRequestBody;
import com.example.registrationweb.repository.RegistrationEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {

    @Autowired private RegistrationEntityRepository registrationEntityRepository;

    @Autowired private CrashSessionService crashSessionService;


    public List<Registration> getRegistrationsByCurrentUser(UserEntity currentUser) {

        var registrationEntities = registrationEntityRepository.findByUser(currentUser);

        return registrationEntities.stream().map(Registration::from).toList();
    }

    public Registration getRegistrationById(Long registrationId, UserEntity currentUser) {

        var registrationEntity = getRegistrationEntityByIdAndUser(registrationId, currentUser);

        return Registration.from(registrationEntity);
    }

    public Registration createRegistration(RegistrationPostRequestBody body, UserEntity currentUser) {

        var crashSessionEntity =
                crashSessionService.getCrashSessionEntityById(body.sessionId());

        registrationEntityRepository.findByUserAndSession(currentUser, crashSessionEntity)
                .ifPresent(registrationEntity -> {
                    throw new RegistrationAlreadyExistsException(
                            registrationEntity.getRegistrationId(), currentUser
                    );
                });

        var registrationEntity = RegistrationEntity.of(currentUser, crashSessionEntity);

        return Registration.from(
                registrationEntityRepository.save(registrationEntity)
        );
    }

    public void deleteRegistrationById(Long registrationId, UserEntity currentUser) {

        var registrationEntity = getRegistrationEntityByIdAndUser(registrationId, currentUser);

        registrationEntityRepository.delete(registrationEntity);
    }

    public RegistrationEntity getRegistrationEntityByIdAndUser(
            Long registrationId, UserEntity userEntity) {

        return registrationEntityRepository
                .findByRegistrationIdAndUser(registrationId, userEntity)
                .orElseThrow(
                        () -> new RegistrationNotFoundException(registrationId, userEntity)
                );
    }

    public CrashSessionRegistrationStatus getCrashSessionRegistrationStatusById(Long sessionId, UserEntity currentUser) {

        var crassSessionEntity = crashSessionService.getCrashSessionEntityById(sessionId);
        var registrationEntity = registrationEntityRepository
                .findByUserAndSession(currentUser, crassSessionEntity);

        return new CrashSessionRegistrationStatus(
                sessionId,
                registrationEntity.isPresent(),
                registrationEntity.map(RegistrationEntity::getRegistrationId).orElse(null)
        );
    }
}
