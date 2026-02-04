package com.community.server.scheduler;

import com.community.server.entity.Subscription;
import com.community.server.repository.SubscriptionRepository;
import com.community.server.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationScheduler {

    private final SubscriptionRepository subscriptionRepository;
    private final NotificationService notificationService;

    // Run daily at 9 AM
    @Scheduled(cron = "0 0 9 * * *")
    public void enableNotifications() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        log.info("Checking subscriptions renewing on {}", tomorrow);

        List<Subscription> subscriptions = subscriptionRepository.findByNextBillingDateAndIsActiveTrue(tomorrow);

        for (Subscription sub : subscriptions) {
            notificationService.sendRenewalNotification(
                    sub.getUser().getEmail(),
                    sub.getServiceName(),
                    sub.getCurrency() + " " + sub.getCost());
        }
    }
}
