package com.example.registrationweb.model.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.Random;

@Entity
@Table(name = "sessionspeaker")
@Getter
@Setter
@EqualsAndHashCode
public class SessionSpeakerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long speakerId;

    @Column(nullable = false)
    private String company;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(nullable = false)
    private String profile;

    public static SessionSpeakerEntity of(
            String company, String name, String description) {

        var entity = new SessionSpeakerEntity();
        entity.setCompany(company);
        entity.setName(name);
        entity.setDescription(description);
        entity.setProfile(
                "https://dev-jayce.github.io/public/profile/"
                        + (new Random().nextInt(100) + 1)
                        + ".png");

        return entity;
    }
}
