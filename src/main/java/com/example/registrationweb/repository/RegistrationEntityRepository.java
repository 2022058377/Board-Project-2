package com.example.registrationweb.repository;

import com.example.registrationweb.model.entity.CrashSessionEntity;
import com.example.registrationweb.model.entity.RegistrationEntity;
import com.example.registrationweb.model.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistrationEntityRepository extends JpaRepository<RegistrationEntity, Long> {

    List<RegistrationEntity> findByUser(UserEntity user);

    Optional<RegistrationEntity> findByRegistrationIdAndUser(Long registrationId, UserEntity user);

    Optional<RegistrationEntity> findByUserAndSession(UserEntity user, CrashSessionEntity session);

    UserEntity user(UserEntity user);
}
