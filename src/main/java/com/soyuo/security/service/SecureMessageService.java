package com.soyuo.security.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class SecureMessageService {

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public String getUserMessage() {
        return "USER 또는 ADMIN 권한이 있는 사용자만 볼 수 있는 페이지입니다.";
    }

    @PreAuthorize("hasRole('ADMIN')")
    public String getAdminMessage() {
        return "ADMIN 권한이 있어야만 접근할 수 있는 관리자 페이지입니다.";
    }
}
