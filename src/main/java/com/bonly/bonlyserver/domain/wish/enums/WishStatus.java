package com.bonly.bonlyserver.domain.wish.enums;

public enum WishStatus {
    ACTIVE,   // 위시에 담김
    IN_PLAN,  // 약속으로 넘어감 (위시 목록에서 숨김)
    REMOVED   // 위시에서 뺐거나 약속이 끝남
}
