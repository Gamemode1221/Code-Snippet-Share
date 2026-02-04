package com.community.server.controller;

import com.community.server.dto.SubscriptionDto;
import com.community.server.dto.SubscriptionResponseDto;
import com.community.server.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @GetMapping
    public List<SubscriptionResponseDto> list(@AuthenticationPrincipal OAuth2User principal) {
        String email = getEmail(principal);
        return subscriptionService.getSubscriptions(email);
    }

    @PostMapping
    public SubscriptionResponseDto create(@AuthenticationPrincipal OAuth2User principal,
            @RequestBody SubscriptionDto dto) {
        String email = getEmail(principal);
        return subscriptionService.createSubscription(email, dto);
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
