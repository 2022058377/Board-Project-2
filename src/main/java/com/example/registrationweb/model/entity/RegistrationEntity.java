package com.example.registrationweb.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Entity
@Table(name = "registration",
    indexes = {
        @Index(
                name = "registration_userid_sessionid_idx",
                columnList = "userid, sessionid",
                unique = true
        )
    })
@Getter
@Setter
public class RegistrationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long registrationId;

    @ManyToOne
    @JoinColumn(name = "userid")
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "sessionid")
    private CrashSessionEntity session;

    @Column
    private ZonedDateTime createDateTime;

    public static RegistrationEntity of(UserEntity user, CrashSessionEntity session) {
        var registrationEntity = new RegistrationEntity();
        registrationEntity.setUser(user);
        registrationEntity.setSession(session);

        return registrationEntity;
    }

    @PrePersist
    public void prePersist() {
        this.createDateTime = ZonedDateTime.now();
    }
}
