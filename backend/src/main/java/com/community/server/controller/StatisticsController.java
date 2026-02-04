package com.community.server.controller;

import com.community.server.dto.MonthlyStatDto;
import com.community.server.service.StatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
public class StatisticsController {

    private final StatisticsService statisticsService;

    @GetMapping("/monthly")
    public List<MonthlyStatDto> getMonthlyStats(@AuthenticationPrincipal OAuth2User principal) {
        String email = getEmail(principal);
        return statisticsService.getMonthlyStats(email);
    }

    private String getEmail(OAuth2User principal) {
        Map<String, Object> attributes = principal.getAttributes();
        if (attributes.containsKey("kakao_account")) {
            Map<String, Object> kakaoAccount = (Map<String, Object>) attributes.get("kakao_account");
            return (String) kakaoAccount.get("email");
        }
        return (String) attributes.get("email");
    }
}
