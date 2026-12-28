package com.bonly.bonlyserver.domain.user.entity;

import com.bonly.bonlyserver.domain.user.enums.TermType;
import com.bonly.bonlyserver.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Entity
@Table(
        name = "term",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_term",
                columnNames = {"type", "version"}
        )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Term extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 20)
    private TermType type;

    @Column(name = "version", nullable = false, length = 20)
    private String version;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @ColumnDefault("true")
    @Column(name = "required", nullable = false)
    private boolean required;

    @Column(name = "effective_at", nullable = false)
    private Instant effectiveAt;

    @Builder
    private Term(TermType type, String version, String title, String content, Boolean required,
                 Instant effectiveAt) {
        this.type = type;
        this.version = version;
        this.title = title;
        this.content = content;
        this.required = required == null || required;
        this.effectiveAt = effectiveAt;
    }
}
