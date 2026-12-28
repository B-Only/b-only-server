package com.bonly.bonlyserver.domain.wish.entity;

import com.bonly.bonlyserver.domain.crew.entity.Crew;
import com.bonly.bonlyserver.domain.place.entity.Place;
import com.bonly.bonlyserver.domain.user.entity.User;
import com.bonly.bonlyserver.domain.wish.enums.PlaceCategory;
import com.bonly.bonlyserver.domain.wish.enums.WishStatus;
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
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "wish",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_wish_crew_place",
                columnNames = {"crew_id", "place_id"}
        )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Wish extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "crew_id", nullable = false)
    private Crew crew;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "place_id", nullable = false)
    private Place place;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "added_by", nullable = false)
    private User addedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 20)
    private PlaceCategory category;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private WishStatus status = WishStatus.ACTIVE;

    @Builder
    private Wish(Crew crew, Place place, User addedBy, PlaceCategory category) {
        this.crew = crew;
        this.place = place;
        this.addedBy = addedBy;
        this.category = category;
    }
}
