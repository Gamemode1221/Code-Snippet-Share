package com.community.server.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class SubscriptionDto {
    private String serviceName;
    private BigDecimal cost;
    private String currency; // "KRW", "USD"
    private String billingCycle; // "MONTHLY", "YEARLY"
    private LocalDate nextBillingDate;
}
