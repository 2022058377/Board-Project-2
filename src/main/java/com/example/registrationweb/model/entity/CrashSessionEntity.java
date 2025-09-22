package com.example.registrationweb.model.entity;

import com.example.registrationweb.model.crashsession.CrashSessionCategory;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Entity
@Table(name = "crashsession")
@Getter
@Setter
public class CrashSessionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sessionId;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String body;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CrashSessionCategory category;

    @Column(nullable = false)
    private ZonedDateTime dateTime;

    @ManyToOne
    @JoinColumn(name = "speakerid")
    private SessionSpeakerEntity speaker;


    public static CrashSessionEntity of(
            String title,
            String body,
            CrashSessionCategory category,
            ZonedDateTime dateTime,
            SessionSpeakerEntity speaker) {

        var entity = new CrashSessionEntity();
        entity.setTitle(title);
        entity.setBody(body);
        entity.setCategory(category);
        entity.setDateTime(dateTime);
        entity.setSpeaker(speaker);

        return entity;
    }
}
