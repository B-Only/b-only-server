package com.bonly.bonlyserver.domain.user.enums;

public enum TermType {
    AGE_14,    // [필수] 만 14세 이상 확인
    SERVICE,   // [필수] 서비스 이용약관
    PRIVACY,   // [필수] 개인정보 수집, 이용 동의
    MARKETING  // [선택] 이벤트, 혜택 알림 받기
}
