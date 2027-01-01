package com.bonly.bonlyserver.domain.moment.entity;

import com.bonly.bonlyserver.domain.plan.entity.Plan;
import com.bonly.bonlyserver.global.entity.BaseSoftDeleteEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "moment")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Moment extends BaseSoftDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "plan_id", nullable = false, unique = true)
    private Plan plan;

    @Column(name = "place_label", length = 50)
    private String placeLabel;

    @Column(name = "open_due_at", nullable = false)
    private Instant openDueAt;

    @Column(name = "opened_at")
    private Instant openedAt;

    @Builder
    private Moment(Plan plan, Instant openDueAt) {
        this.plan = plan;
        this.openDueAt = openDueAt;
    }
}
