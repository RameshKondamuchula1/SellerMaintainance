package com.seller.maintinance.model;

import com.seller.maintinance.enums.DeliveryStatus;
import com.seller.maintinance.enums.PaymentStatus;
import com.seller.maintinance.enums.PlatformName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerReport {

    private String productName;
    private PlatformName platformName;
    private String platformProductId;
    private BigDecimal amount;
    private DeliveryStatus deliveryStatus;
    private PaymentStatus paymentStatus;
    private LocalDate orderDate;
    private String remarks;
    private boolean isDefect;
}
