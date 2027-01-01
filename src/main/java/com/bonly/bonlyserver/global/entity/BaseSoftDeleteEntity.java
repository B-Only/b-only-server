package com.bonly.bonlyserver.global.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

import java.time.Instant;

@MappedSuperclass
@Getter
public abstract class BaseSoftDeleteEntity extends BaseEntity{

    @Column(name = "deleted_at")
    private Instant deletedAt;

    public void markDeleted(Instant deletedAt) {
        this.deletedAt = deletedAt;
    }
}
