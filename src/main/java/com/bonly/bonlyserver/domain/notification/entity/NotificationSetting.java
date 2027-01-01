package com.bonly.bonlyserver.domain.notification.entity;

import com.bonly.bonlyserver.domain.user.entity.User;
import com.bonly.bonlyserver.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "notification_setting")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class NotificationSetting extends BaseEntity {

    @Id
    private Long userId;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "nudge", nullable = false)
    private boolean nudge = true;

    @Column(name = "plan_day", nullable = false)
    private boolean planDay = true;

    @Column(name = "best_cut", nullable = false)
    private boolean bestCut = true;

    @Column(name = "moment_opened", nullable = false)
    private boolean momentOpened = true;

    @Column(name = "moment_reaction", nullable = false)
    private boolean momentReaction = true;

    @Builder
    private NotificationSetting(User user) {
        this.user = user;
    }
}
