package com.bonly.bonlyserver.domain.place.entity;

import com.bonly.bonlyserver.domain.place.enums.PlaceCategory;
import com.bonly.bonlyserver.domain.place.enums.PlaceStatus;
import com.bonly.bonlyserver.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "place")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Place extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "google_place_id", nullable = false, length = 512, unique = true)
    private String googlePlaceId;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 20)
    private PlaceCategory category;

    @Column(name = "lat", precision = 10, scale = 7)
    private BigDecimal lat;

    @Column(name = "lng", precision = 10, scale = 7)
    private BigDecimal lng;

    @Column(name = "loc_cached_at")
    private Instant locCachedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private PlaceStatus status = PlaceStatus.OPEN;

    @Column(name = "place_id_checked_at", nullable = false)
    private Instant placeIdCheckedAt;

    @Builder
    private Place(String googlePlaceId, PlaceCategory category, BigDecimal lat, BigDecimal lng,
                  Instant locCachedAt, Instant placeIdCheckedAt) {
        this.googlePlaceId = googlePlaceId;
        this.category = category;
        this.lat = lat;
        this.lng = lng;
        this.locCachedAt = locCachedAt;
        this.placeIdCheckedAt = placeIdCheckedAt;
    }
}
