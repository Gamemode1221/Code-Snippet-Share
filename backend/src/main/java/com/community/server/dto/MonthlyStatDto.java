package com.community.server.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class MonthlyStatDto {
    private int month; // 1-12
    private BigDecimal totalCostKRW;
}
