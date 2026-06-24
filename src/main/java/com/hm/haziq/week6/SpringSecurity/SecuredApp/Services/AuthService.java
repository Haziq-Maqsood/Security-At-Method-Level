package com.hm.haziq.week6.SpringSecurity.SecuredApp.Services;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.LogInDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.LoginResponseDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;
    private final UserService userService;
    private final SessionService sessionService;

    public LoginResponseDTO login(LogInDTO logInDTO) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(logInDTO.getEmail(), logInDTO.getPassword())
        );
        UserEntity user = (UserEntity) authentication.getPrincipal();
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        sessionService.generateNewSession(user, refreshToken);
        return new LoginResponseDTO(user.getId(), accessToken, refreshToken);

    }

    public LoginResponseDTO getRefreshToken(String refreshToken) {
        UserEntity user = userService.getUserById(jwtService.getUserIdFromToken(refreshToken));
        sessionService.validSession(refreshToken);
        return  new LoginResponseDTO(user.getId(), jwtService.generateAccessToken(user), refreshToken);
    }
}
