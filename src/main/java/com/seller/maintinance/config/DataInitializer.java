package com.seller.maintinance.config;

import com.seller.maintinance.repository.SellerOrderReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final SellerOrderReportRepository sellerOrderReportRepository;
    private final SampleDataSeeder sampleDataSeeder;

    @Bean
    CommandLineRunner seedSellerData() {
        return args -> {
            if (sellerOrderReportRepository.count() > 0) {
                return;
            }
            sampleDataSeeder.seed();
        };
    }
}
