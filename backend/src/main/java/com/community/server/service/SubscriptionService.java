package com.community.server.service;

import com.community.server.dto.SubscriptionDto;
import com.community.server.dto.SubscriptionResponseDto;
import com.community.server.entity.Subscription;
import com.community.server.entity.User;
import com.community.server.repository.SubscriptionRepository;
import com.community.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    public List<SubscriptionResponseDto> getSubscriptions(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return subscriptionRepository.findByUserId(user.getId()).stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public SubscriptionResponseDto createSubscription(String email, SubscriptionDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Subscription subscription = Subscription.builder()
                .user(user)
                .serviceName(dto.getServiceName())
                .cost(dto.getCost())
                .currency(dto.getCurrency())
                .billingCycle(dto.getBillingCycle())
                .nextBillingDate(dto.getNextBillingDate())
                .isActive(true)
                .build();

        return toResponseDto(subscriptionRepository.save(subscription));
    }

    // Helper mapper
    private SubscriptionResponseDto toResponseDto(Subscription s) {
        return SubscriptionResponseDto.builder()
                .id(s.getId())
                .serviceName(s.getServiceName())
                .cost(s.getCost())
                .currency(s.getCurrency())
                .billingCycle(s.getBillingCycle())
                .nextBillingDate(s.getNextBillingDate())
                .isActive(s.isActive())
                .build();
    }
}
