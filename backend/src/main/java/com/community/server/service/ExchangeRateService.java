package com.community.server.service;

import com.community.server.entity.ExchangeRate;
import com.community.server.repository.ExchangeRateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExchangeRateService {

    private final ExchangeRateRepository exchangeRateRepository;
    private final WebClient webClient = WebClient.create();

    // Fetch USD rates every hour
    @Scheduled(fixedRate = 3600000)
    public void updateRates() {
        log.info("Updating exchange rates...");
        try {
            Map response = webClient.get()
                    .uri("https://open.er-api.com/v6/latest/USD")
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            if (response != null && response.containsKey("rates")) {
                Map<String, Number> rates = (Map<String, Number>) response.get("rates");

                // Save KRW rate (USD bases)
                saveRate("USD", "KRW", new BigDecimal(rates.get("KRW").toString()));
                // Save other rates if needed
            }
        } catch (Exception e) {
            log.error("Failed to update rates", e);
        }
    }

    private void saveRate(String base, String target, BigDecimal rateVal) {
        ExchangeRate rate = exchangeRateRepository.findByBaseCurrencyAndTargetCurrency(base, target)
                .orElse(ExchangeRate.builder()
                        .baseCurrency(base)
                        .targetCurrency(target)
                        .build());
        rate.setRate(rateVal);
        rate.setLastUpdated(LocalDateTime.now());
        exchangeRateRepository.save(rate);
    }

    public BigDecimal convert(BigDecimal amount, String from, String to) {
        if (from.equals(to))
            return amount;

        // Simplified: Assuming we only store USD -> Target
        // If from=USD, to=KRW
        if ("USD".equals(from)) {
            ExchangeRate rate = exchangeRateRepository.findByBaseCurrencyAndTargetCurrency("USD", to)
                    .orElseThrow(() -> new RuntimeException("Rate not found"));
            return amount.multiply(rate.getRate());
        }

        // If from=KRW, to=USD (Inverse)
        if ("USD".equals(to)) {
            ExchangeRate rate = exchangeRateRepository.findByBaseCurrencyAndTargetCurrency("USD", from)
                    .orElseThrow(() -> new RuntimeException("Rate not found"));
            return amount.divide(rate.getRate(), 2, RoundingMode.HALF_UP);
        }

        // Fallback for demo
        return amount;
    }
}
