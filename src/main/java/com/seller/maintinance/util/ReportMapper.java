package com.seller.maintinance.util;

import com.seller.maintinance.dto.response.PlatformOrderResponse;
import com.seller.maintinance.dto.response.ProductReportResponse;
import com.seller.maintinance.entity.SellerOrderReport;
import com.seller.maintinance.model.SellerReport;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ReportMapper {

    private ReportMapper() {
    }

    public static SellerReport toModel(SellerOrderReport entity) {
        return SellerReport.builder()
                .productName(entity.getProduct().getProductName())
                .platformName(entity.getPlatformName())
                .platformProductId(entity.getPlatformProductId())
                .amount(entity.getAmount())
                .deliveryStatus(entity.getDeliveryStatus())
                .paymentStatus(entity.getPaymentStatus())
                .orderDate(entity.getOrderDate())
                .remarks(resolveRemarks(entity))
                .isDefect(entity.isDefect())
                .build();
    }

    public static PlatformOrderResponse toPlatformResponse(SellerOrderReport entity) {
        SellerReport model = toModel(entity);
        return PlatformOrderResponse.builder()
                .platformName(model.getPlatformName())
                .productId(model.getPlatformProductId())
                .amount(model.getAmount())
                .deliveryStatus(model.getDeliveryStatus())
                .paymentStatus(model.getPaymentStatus())
                .orderDate(model.getOrderDate())
                .remarks(model.getRemarks())
                .isDefect(model.isDefect())
                .build();
    }

    public static List<ProductReportResponse> groupByProduct(List<SellerOrderReport> entities) {
        Map<String, List<PlatformOrderResponse>> grouped = new LinkedHashMap<>();

        for (SellerOrderReport entity : entities) {
            String productName = entity.getProduct().getProductName();
            grouped.computeIfAbsent(productName, key -> new ArrayList<>())
                    .add(toPlatformResponse(entity));
        }

        return grouped.entrySet().stream()
                .map(entry -> ProductReportResponse.builder()
                        .productName(entry.getKey())
                        .platforms(entry.getValue())
                        .build())
                .toList();
    }

    private static String resolveRemarks(SellerOrderReport entity) {
        if (StringUtils.hasText(entity.getReturnReason())) {
            return entity.getReturnReason().trim();
        }
        return entity.getDeliveryStatus().name();
    }
}
