package com.community.server.service;

import com.community.server.dto.MonthlyStatDto;
import com.community.server.entity.Subscription;
import com.community.server.entity.User;
import com.community.server.repository.SubscriptionRepository;
import com.community.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StatisticsService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final ExchangeRateService exchangeRateService;

    public List<MonthlyStatDto> getMonthlyStats(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Subscription> subs = subscriptionRepository.findByUserId(user.getId());

        // Simple logic: Assume all active subscriptions are paid this month.
        // In real app, we'd check billing history or multiple cycles.
        // Here we project the *current* monthly cost of all active subs.

        BigDecimal totalMonthlyKRW = BigDecimal.ZERO;

        for (Subscription sub : subs) {
            if (!sub.isActive())
                continue;

            BigDecimal cost = sub.getCost();
            // Convert to Monthly if Yearly
            if ("YEARLY".equalsIgnoreCase(sub.getBillingCycle())) {
                cost = cost.divide(BigDecimal.valueOf(12), 2, BigDecimal.ROUND_HALF_UP);
            }

            // Convert to KRW
            BigDecimal costKRW = exchangeRateService.convert(cost, sub.getCurrency(), "KRW");
            totalMonthlyKRW = totalMonthlyKRW.add(costKRW);
        }

        // Return 12 months (Mock: just showing equal projection or current month)
        // Ideally we'd look at created_at and history.
        // Let's return just 1 entry for "Current Projected Monthly" or 12 entries if we
        // want a chart.
        // Let's make a chart of "Projected Yearly View" -> 12 bars.

        List<MonthlyStatDto> result = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            result.add(MonthlyStatDto.builder()
                    .month(i)
                    .totalCostKRW(totalMonthlyKRW) // Flat projection
                    .build());
        }
        return result;
    }
}
