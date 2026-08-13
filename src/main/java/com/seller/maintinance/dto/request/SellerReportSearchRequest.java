package com.seller.maintinance.dto.request;

import com.seller.maintinance.enums.DeliveryStatus;
import com.seller.maintinance.enums.PaymentStatus;
import com.seller.maintinance.enums.PlatformName;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerReportSearchRequest {

    private String productName;

    private PlatformName platformName;

    @NotNull(message = "fromDate is mandatory")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fromDate;

    @NotNull(message = "toDate is mandatory")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate toDate;

    private DeliveryStatus deliveryStatus;

    private PaymentStatus paymentStatus;

    /** When non-null, filter orders by defect flag (true = defect products only). */
    private Boolean isDefect;

    @Builder.Default
    private int page = 0;

    @Builder.Default
    private int size = 50;
}
