package com.seller.maintinance.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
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
public class PlatformOrderResponse {

    private PlatformName platformName;

    @JsonProperty("product_id")
    private String productId;

    private BigDecimal amount;
    private DeliveryStatus deliveryStatus;
    private PaymentStatus paymentStatus;
    private LocalDate orderDate;
    private String remarks;

    @JsonProperty("isDefect")
    private boolean isDefect;
}
