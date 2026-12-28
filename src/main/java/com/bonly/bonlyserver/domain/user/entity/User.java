package com.bonly.bonlyserver.domain.user.entity;

import com.bonly.bonlyserver.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kakao_id", length = 50, unique = true)
    private String kakaoId;

    @Column(name = "name", length = 10)
    private String name;

    @Column(name = "status_message", length = 30)
    private String statusMessage;

    @Column(name = "profile_image_key", length = 255)
    private String profileImageKey;

    @Column(name = "withdrawn_at")
    private Instant withdrawnAt;

    @Builder
    private User(String kakaoId, String name, String statusMessage, String profileImageKey) {
        this.kakaoId = kakaoId;
        this.name = name;
        this.statusMessage = statusMessage;
        this.profileImageKey = profileImageKey;
    }
}
