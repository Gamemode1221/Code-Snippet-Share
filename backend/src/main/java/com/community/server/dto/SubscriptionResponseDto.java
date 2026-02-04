package com.community.server.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class SubscriptionResponseDto {
    private Long id;
    private String serviceName;
    private BigDecimal cost;
    private String currency;
    private String billingCycle;
    private LocalDate nextBillingDate;
    private boolean isActive;
}
