package com.bonly.bonlyserver.domain.notification.enums;

public enum NotificationType {
    NUDGE,           // 콕 찌르기
    PLAN_DAY,        // 약속 당일
    PLAN_CANCELED,   // 약속 직접 취소
    BEST_CUT,        // 베스트 컷 모으기
    MOMENT_OPENED,   // 모먼트 공개
    MOMENT_LIKE,     // 모먼트 좋아요
    MOMENT_COMMENT   // 모먼트 댓글, 답글
}
