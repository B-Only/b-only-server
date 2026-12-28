package com.bonly.bonlyserver.domain.plan.entity;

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
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(
        name = "plan_available_date",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_plan_available_date",
                columnNames = {"participant_id", "available_date"}
        )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PlanAvailableDate extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "participant_id", nullable = false)
    private PlanParticipant participant;

    @Column(name = "available_date", nullable = false)
    private LocalDate availableDate;

    @Builder
    private PlanAvailableDate(PlanParticipant participant, LocalDate availableDate) {
        this.participant = participant;
        this.availableDate = availableDate;
    }
}
