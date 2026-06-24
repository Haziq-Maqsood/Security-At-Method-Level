package com.hm.haziq.week6.SpringSecurity.SecuredApp.Services;


import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.SessionEntity;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.UserEntity;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Repositories.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {
    private final SessionRepository sessionRepository;
    private final int SESSION_LIMIT = 2;


    public void generateNewSession(UserEntity user, String refreshToken) {
        List<SessionEntity> userSessions = sessionRepository.findByUser(user);
        if (userSessions.size() == SESSION_LIMIT) {
            userSessions.sort(Comparator.comparing(SessionEntity::getLastUsedAt));
            sessionRepository.delete(userSessions.getFirst());
        }

        sessionRepository.save(SessionEntity.builder()
                .user(user)
                .refreshToken(refreshToken)
                .build());

    }

    public void validSession(String refreshToken) {
        SessionEntity session = sessionRepository.findByRefreshToken(refreshToken).orElseThrow(() -> new SessionAuthenticationException("Invalid refresh token"));
        session.setLastUsedAt(LocalDateTime.now());
        sessionRepository.save(session);
    }

    public void invalidatedSession(String refreshToken) {
        sessionRepository.delete(sessionRepository.findByRefreshToken(refreshToken).orElseThrow(() -> new SessionAuthenticationException("Invalid refresh token")));
    }
}
