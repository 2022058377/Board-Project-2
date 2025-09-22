package com.example.registrationweb.repository;

import com.example.registrationweb.model.entity.CrashSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CrashSessionEntityRepository extends JpaRepository<CrashSessionEntity, Long> {
}
