package com.bonly.bonlyserver.domain.moment.entity;

import com.bonly.bonlyserver.domain.user.entity.User;
import com.bonly.bonlyserver.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "moment_comment")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MomentComment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "moment_id", nullable = false)
    private Moment moment;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private MomentComment parent;

    @Column(name = "content", nullable = false, length = 1000)
    private String content;

    @Builder
    private MomentComment(Moment moment, User user, MomentComment parent, String content) {
        this.moment = moment;
        this.user = user;
        this.parent = parent;
        this.content = content;
    }
}
