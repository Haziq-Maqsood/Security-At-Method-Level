package com.hm.haziq.week6.SpringSecurity.SecuredApp.Controller;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.LogInDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.LoginResponseDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.SignUpDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.UserDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Services.AuthService;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Services.SessionService;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Services.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    private final AuthService authService;
    private final SessionService sessionService;

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signup(@RequestBody SignUpDTO signUpDTO) {
        return ResponseEntity.ok(userService.signup(signUpDTO));
    }
    @PostMapping("login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LogInDTO logInDTO, HttpServletResponse response) {
        LoginResponseDTO tokens = authService.login(logInDTO);
        Cookie cookie = new Cookie("token", tokens.getRefreshToken());
        cookie.setHttpOnly(true);
        response.addCookie(cookie);

        return ResponseEntity.ok(tokens);
    }
    @PostMapping("/refresh-token")
    public ResponseEntity<LoginResponseDTO> refreshToken(HttpServletRequest request) {
        String refreshToken = Arrays.stream(request.getCookies())
                .filter(cookie -> "token".equals(cookie.getName()))
                .findFirst()
                .map(Cookie::getValue)
                .orElseThrow(()-> new AuthenticationServiceException("Invalid refresh token"));

        LoginResponseDTO loginResponseDTO = authService.getRefreshToken(refreshToken);
        return ResponseEntity.ok(loginResponseDTO);

    }
    @PostMapping("/Logout")
    public ResponseEntity<String> Logout(HttpServletRequest request) {
        String refreshToken = Arrays.stream(request.getCookies())
                .filter(cookie -> "token".equals(cookie.getName()))
                .findFirst()
                .map(Cookie::getValue)
                .orElseThrow(()-> new AuthenticationServiceException("Invalid refresh token"));
        sessionService.invalidatedSession(refreshToken);
return ResponseEntity.ok("Logout");

    }

}
