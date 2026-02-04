package com.community.server.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "subscriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String serviceName;

    @Column(nullable = false)
    private BigDecimal cost;

    @Column(nullable = false)
    private String currency; // KRW, USD, etc.

    @Column(nullable = false)
    private String billingCycle; // MONTHLY, YEARLY

    @Column(nullable = false)
    private LocalDate nextBillingDate;

    @Column(nullable = false)
    private boolean isActive;
}
