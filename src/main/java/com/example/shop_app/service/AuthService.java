package com.example.shop_app.service;

import com.example.shop_app.config.JwtTokenProvider;
import com.example.shop_app.domain.Member;
import com.example.shop_app.dto.LoginRequest;
import com.example.shop_app.dto.LoginResponse;
import com.example.shop_app.dto.MemberResponse;
import com.example.shop_app.dto.SignupRequest;
import com.example.shop_app.exception.DuplicateEmailException;
import com.example.shop_app.exception.LoginFailedException;
import com.example.shop_app.repository.MemberRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    public static final String LOGIN_MEMBER_ID = "LOGIN_MEMBER_ID";

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public MemberResponse signup(SignupRequest request) {
        if (memberRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException();
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        Member member = new Member(request.getEmail(), encodedPassword, request.getNickname());
        Member savedMember = memberRepository.save(member);

        return MemberResponse.from(savedMember);
    }

    public MemberResponse sessionLogin(LoginRequest request, HttpSession session) {
        Member member = authenticateMember(request);
        session.setAttribute(LOGIN_MEMBER_ID, member.getId());

        return MemberResponse.from(member);
    }

    public LoginResponse jwtLogin(LoginRequest request) {
        Member member = authenticateMember(request);

        String accessToken = jwtTokenProvider.createToken(member);

        return LoginResponse.of(accessToken, member);
    }

    private Member authenticateMember(LoginRequest request) {
        Member member = memberRepository.findByEmail(request.getEmail())
                .orElseThrow(LoginFailedException::new);

        if (!passwordEncoder.matches(request.getPassword(), member.getPassword())) {
            throw new LoginFailedException();
        }

        return member;
    }
}
