package com.seller.maintinance.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "seller.report.pagination")
public class SellerReportProperties {

    private int defaultPageSize = 50;
}
