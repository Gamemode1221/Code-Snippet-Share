package com.community.server.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationService {

    // In a real app, inject JavaMailSender here

    public void sendRenewalNotification(String email, String serviceName, Object cost) {
        log.info("Sending EMAIL to {}: Your subscription '{}' is renewing tomorrow for {}", email, serviceName, cost);
        // mailSender.send(...)
    }
}
