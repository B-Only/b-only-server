package com.bonly.bonlyserver.domain.chat.enums;

public enum MessageType {
    TEXT,               // 글 메시지
    IMAGE,              // 사진 메시지
    PLACE_SHARE,        // 장소 공유 카드
    MOMENT_SHARE,       // 모먼트 공유 카드
    PLAN_PROPOSED,      // 약속 제안
    PLAN_REPROPOSED,    // 다른 기간으로 다시 제안
    PLAN_NO_OVERLAP,    // 겹치는 날 없음
    PLAN_PERIOD_ENDED,  // 고르는 기간 종료
    PLAN_CONFIRMED,     // 약속 확정
    PLAN_CANCELED,      // 약속 취소
    GROUP_CREATED,      // 채팅방 생성
    MEMBER_JOINED,      // 멤버 입장
    MEMBER_LEFT,        // 멤버 퇴장
}
