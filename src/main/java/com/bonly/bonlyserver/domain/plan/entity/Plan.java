package com.bonly.bonlyserver.domain.plan.entity;

import com.bonly.bonlyserver.domain.group.entity.Group;
import com.bonly.bonlyserver.domain.place.entity.Place;
import com.bonly.bonlyserver.domain.plan.enums.PlanStatus;
import com.bonly.bonlyserver.domain.user.entity.User;
import com.bonly.bonlyserver.domain.wish.entity.Wish;
import com.bonly.bonlyserver.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
import org.hibernate.annotations.GeneratedColumn;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "plan")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Plan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "place_id", nullable = false)
    private Place place;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "proposer_id", nullable = false)
    private User proposer;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private PlanStatus status = PlanStatus.NEGOTIATING;

    @Column(name = "round", nullable = false)
    private int round = 1;

    @Column(name = "period_start", nullable = false)
    private LocalDate periodStart;

    @Column(name = "period_end", nullable = false)
    private LocalDate periodEnd;

    @Column(name = "confirmed_date")
    private LocalDate confirmedDate;

    @Column(name = "confirmed_at")
    private Instant confirmedAt;

    @Column(name = "auto_cancel_date")
    private LocalDate autoCancelDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "canceled_by")
    private User canceledBy;

    @Column(name = "canceled_at")
    private Instant canceledAt;

    @GeneratedColumn("case when status in ('NEGOTIATING', 'CONFIRMED') then group_id end")
    @Column(name = "active_group_id", unique = true)
    private Long activeGroupId;

    @Builder
    private Plan(Wish wish, User proposer, LocalDate periodStart, LocalDate periodEnd) {
        this.group = wish.getGroup();
        this.place = wish.getPlace();
        this.proposer = proposer;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
    }
}
