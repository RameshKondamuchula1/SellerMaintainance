package com.seller.maintinance.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.seller.maintinance.repository")
@EnableTransactionManagement
@EnableConfigurationProperties(SellerReportProperties.class)
public class JpaConfig {
}
