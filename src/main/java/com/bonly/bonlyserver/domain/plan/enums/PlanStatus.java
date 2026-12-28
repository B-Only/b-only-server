package com.bonly.bonlyserver.domain.plan.enums;

public enum PlanStatus {
    NEGOTIATING,  // 날짜 정하는 중
    NO_OVERLAP,   // 겹치는 날 없음 (고르는 기간이 끝난 경우 포함)
    CONFIRMED,    // 날짜 확정
    COMPLETED,    // 약속이 끝남
    CANCELED      // 취소됨 (직접 취소, 자동 취소)
}
