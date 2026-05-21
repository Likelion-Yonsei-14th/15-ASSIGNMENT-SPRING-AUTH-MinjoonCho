package com.example.shop_app.controller;

import com.example.shop_app.dto.LoginRequest;
import com.example.shop_app.dto.LoginResponse;
import com.example.shop_app.dto.MemberResponse;
import com.example.shop_app.dto.SignupRequest;
import com.example.shop_app.service.AuthService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<MemberResponse> signup(@RequestBody SignupRequest request) {
        MemberResponse response = authService.signup(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/session/login")
    public ResponseEntity<MemberResponse> sessionLogin(
            @RequestBody LoginRequest request,
            HttpSession session
    ) {
        MemberResponse response = authService.sessionLogin(request, session);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/session/logout")
    public ResponseEntity<Map<String, String>> sessionLogout(HttpSession session) {
        session.invalidate();

        return ResponseEntity.ok(
                Map.of("message", "로그아웃되었습니다.")
        );
    }

    @PostMapping("/jwt/login")
    public ResponseEntity<LoginResponse> jwtLogin(@RequestBody LoginRequest request) {
        LoginResponse response = authService.jwtLogin(request);

        return ResponseEntity.ok(response);
    }
}
