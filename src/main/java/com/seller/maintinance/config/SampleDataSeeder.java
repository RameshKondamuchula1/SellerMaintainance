package com.seller.maintinance.config;

import com.seller.maintinance.entity.Product;
import com.seller.maintinance.entity.SellerOrderReport;
import com.seller.maintinance.enums.DeliveryStatus;
import com.seller.maintinance.enums.PaymentStatus;
import com.seller.maintinance.enums.PlatformName;
import com.seller.maintinance.enums.ProductCategory;
import com.seller.maintinance.repository.ProductRepository;
import com.seller.maintinance.repository.SellerOrderReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SampleDataSeeder {

    private static final int ORDER_SPAN_DAYS = 400;
    private static final int STATUS_CYCLES_PER_PRODUCT_PLATFORM = 3;

    private static final List<StatusPair> VALID_STATUS_PAIRS = List.of(
            new StatusPair(DeliveryStatus.DELIVERED, PaymentStatus.RECEIVED),
            new StatusPair(DeliveryStatus.DELIVERED, PaymentStatus.PENDING_AT_PLATFORM),
            new StatusPair(DeliveryStatus.IN_TRANSIT, PaymentStatus.PENDING_AT_PLATFORM),
            new StatusPair(DeliveryStatus.WAITING_FOR_RETURN_PICKUP, PaymentStatus.REFUND_ISSUE_PENDING),
            new StatusPair(DeliveryStatus.RETURN_IN_TRANSIT, PaymentStatus.REFUND_ISSUE_PENDING),
            new StatusPair(DeliveryStatus.RETURN_IN_TRANSIT, PaymentStatus.REFUND_COMPLETED),
            new StatusPair(DeliveryStatus.RETUEN_RECEIVED, PaymentStatus.REFUND_COMPLETED));

    /** Defect remarks — seller should contact dealer for replacement. */
    private static final List<String> DEFECT_REASONS = List.of(
            "Item missing",
            "Label tampered",
            "Item not working as expected",
            "Item damaged",
            "Delivered damaged item",
            "Item damaged during shipping",
            "Screen defect reported",
            "Accessories missing in box",
            "Battery heating too much",
            "Camera malfunction after delivery",
            "Speaker quality issue",
            "Packaging tampered on arrival",
            "Product not as described",
            "Received refurbished instead of new");

    /** Non-defect return remarks (changed mind, duplicate, wrong order, etc.). */
    private static final List<String> NON_DEFECT_REASONS = List.of(
            "Customer changed mind",
            "Duplicate order placed",
            "Placed wrong order",
            "Wrong color received",
            "Ordered by mistake");

    private static final List<ProductSeed> PRODUCT_CATALOG = List.of(
            // Apple mobiles
            new ProductSeed("iPhone 15 Pro", "Apple", ProductCategory.MOBILE, "APP", "IPH15P"),
            new ProductSeed("iPhone 15 Pro Max", "Apple", ProductCategory.MOBILE, "APP", "IPH15M"),
            new ProductSeed("iPhone 15", "Apple", ProductCategory.MOBILE, "APP", "IPH15"),
            new ProductSeed("iPhone 14", "Apple", ProductCategory.MOBILE, "APP", "IPH14"),
            new ProductSeed("iPhone 13", "Apple", ProductCategory.MOBILE, "APP", "IPH13"),
            new ProductSeed("iPhone SE", "Apple", ProductCategory.MOBILE, "APP", "IPHSE"),
            // Samsung mobiles
            new ProductSeed("Samsung Galaxy S26 ProMax", "Samsung", ProductCategory.MOBILE, "SAM", "S26PM"),
            new ProductSeed("Samsung Galaxy S24 Ultra", "Samsung", ProductCategory.MOBILE, "SAM", "S24UL"),
            new ProductSeed("Samsung Galaxy S24", "Samsung", ProductCategory.MOBILE, "SAM", "S24"),
            new ProductSeed("Samsung Galaxy S23 FE", "Samsung", ProductCategory.MOBILE, "SAM", "S23FE"),
            new ProductSeed("Samsung Galaxy A55", "Samsung", ProductCategory.MOBILE, "SAM", "A55"),
            new ProductSeed("Samsung Galaxy M55", "Samsung", ProductCategory.MOBILE, "SAM", "M55"),
            new ProductSeed("Samsung Galaxy Z Fold 6", "Samsung", ProductCategory.MOBILE, "SAM", "ZF6"),
            // OnePlus mobiles
            new ProductSeed("OnePlus 12", "OnePlus", ProductCategory.MOBILE, "ONE", "OP12"),
            new ProductSeed("OnePlus 12R", "OnePlus", ProductCategory.MOBILE, "ONE", "OP12R"),
            new ProductSeed("OnePlus Nord CE 4", "OnePlus", ProductCategory.MOBILE, "ONE", "NCE4"),
            new ProductSeed("OnePlus Nord 4", "OnePlus", ProductCategory.MOBILE, "ONE", "NRD4"),
            new ProductSeed("OnePlus Open", "OnePlus", ProductCategory.MOBILE, "ONE", "OPEN"),
            // Oppo mobiles
            new ProductSeed("Oppo Reno 11", "Oppo", ProductCategory.MOBILE, "OPP", "RN11"),
            new ProductSeed("Oppo Reno 11 Pro", "Oppo", ProductCategory.MOBILE, "OPP", "RN11P"),
            new ProductSeed("Oppo A79", "Oppo", ProductCategory.MOBILE, "OPP", "A79"),
            new ProductSeed("Oppo F25 Pro", "Oppo", ProductCategory.MOBILE, "OPP", "F25P"),
            new ProductSeed("Oppo Find X7", "Oppo", ProductCategory.MOBILE, "OPP", "FX7"),
            // Vivo mobiles
            new ProductSeed("Vivo V30 Pro", "Vivo", ProductCategory.MOBILE, "VIV", "V30P"),
            new ProductSeed("Vivo V30", "Vivo", ProductCategory.MOBILE, "VIV", "V30"),
            new ProductSeed("Vivo Y200", "Vivo", ProductCategory.MOBILE, "VIV", "Y200"),
            new ProductSeed("Vivo Y100", "Vivo", ProductCategory.MOBILE, "VIV", "Y100"),
            new ProductSeed("Vivo X100", "Vivo", ProductCategory.MOBILE, "VIV", "X100"),
            new ProductSeed("Vivo T3 5G", "Vivo", ProductCategory.MOBILE, "VIV", "T3"),
            // Apple accessories
            new ProductSeed("iPhone 15 Pro Case", "Apple", ProductCategory.MOBILE_ACCESSORY, "APP", "IPC15"),
            new ProductSeed("Apple MagSafe Charger", "Apple", ProductCategory.MOBILE_ACCESSORY, "APP", "MAG"),
            new ProductSeed("Apple Lightning Cable", "Apple", ProductCategory.MOBILE_ACCESSORY, "APP", "LGT"),
            new ProductSeed("Apple AirPods Pro Case", "Apple", ProductCategory.MOBILE_ACCESSORY, "APP", "APC"),
            // Samsung accessories
            new ProductSeed("Samsung Galaxy S24 Screen Guard", "Samsung", ProductCategory.MOBILE_ACCESSORY, "SAM", "SGD"),
            new ProductSeed("Samsung Galaxy Buds FE", "Samsung", ProductCategory.MOBILE_ACCESSORY, "SAM", "BUD"),
            new ProductSeed("Samsung Wireless Charger", "Samsung", ProductCategory.MOBILE_ACCESSORY, "SAM", "WCH"),
            new ProductSeed("Samsung S Pen Pro", "Samsung", ProductCategory.MOBILE_ACCESSORY, "SAM", "SPN"),
            // OnePlus accessories
            new ProductSeed("OnePlus 12 Fast Charger", "OnePlus", ProductCategory.MOBILE_ACCESSORY, "ONE", "CHG"),
            new ProductSeed("OnePlus Buds 3", "OnePlus", ProductCategory.MOBILE_ACCESSORY, "ONE", "BD3"),
            new ProductSeed("OnePlus USB-C Cable", "OnePlus", ProductCategory.MOBILE_ACCESSORY, "ONE", "USBC"),
            // Oppo accessories
            new ProductSeed("Oppo Reno 11 Earbuds", "Oppo", ProductCategory.MOBILE_ACCESSORY, "OPP", "EBD"),
            new ProductSeed("Oppo Enco Air 3", "Oppo", ProductCategory.MOBILE_ACCESSORY, "OPP", "EA3"),
            new ProductSeed("Oppo Silicone Case", "Oppo", ProductCategory.MOBILE_ACCESSORY, "OPP", "SLC"),
            // Vivo accessories
            new ProductSeed("Vivo V30 Pro Back Cover", "Vivo", ProductCategory.MOBILE_ACCESSORY, "VIV", "BCK"),
            new ProductSeed("Vivo Wired Earphones", "Vivo", ProductCategory.MOBILE_ACCESSORY, "VIV", "WEP"),
            new ProductSeed("Vivo Tempered Glass", "Vivo", ProductCategory.MOBILE_ACCESSORY, "VIV", "TGL"));

    private final ProductRepository productRepository;
    private final SellerOrderReportRepository sellerOrderReportRepository;

    @Transactional
    public void seed() {
        LocalDateTime now = LocalDateTime.now();
        List<Product> products = persistProducts();
        List<SellerOrderReport> orders = buildOrders(products, now);
        sellerOrderReportRepository.saveAll(orders);
    }

    private List<Product> persistProducts() {
        List<Product> products = new ArrayList<>(PRODUCT_CATALOG.size());
        for (ProductSeed seed : PRODUCT_CATALOG) {
            products.add(productRepository.save(Product.builder()
                    .productName(seed.name())
                    .brand(seed.brand())
                    .category(seed.category())
                    .build()));
        }
        return products;
    }

    private List<SellerOrderReport> buildOrders(List<Product> products, LocalDateTime timestamp) {
        List<SellerOrderReport> orders = new ArrayList<>();
        int sequence = 1000;
        PlatformName[] platforms = PlatformName.values();

        for (int productIndex = 0; productIndex < products.size(); productIndex++) {
            Product product = products.get(productIndex);
            ProductSeed seed = PRODUCT_CATALOG.get(productIndex);

            for (PlatformName platform : platforms) {
                for (int cycle = 0; cycle < STATUS_CYCLES_PER_PRODUCT_PLATFORM; cycle++) {
                    for (int pairIndex = 0; pairIndex < VALID_STATUS_PAIRS.size(); pairIndex++) {
                        int combinationIndex = productIndex * platforms.length * STATUS_CYCLES_PER_PRODUCT_PLATFORM
                                * VALID_STATUS_PAIRS.size()
                                + platform.ordinal() * STATUS_CYCLES_PER_PRODUCT_PLATFORM * VALID_STATUS_PAIRS.size()
                                + cycle * VALID_STATUS_PAIRS.size()
                                + pairIndex;

                        StatusPair statusPair = VALID_STATUS_PAIRS.get(pairIndex);
                        sequence++;
                        ReturnMeta returnMeta = resolveReturnMeta(statusPair.deliveryStatus(), combinationIndex);

                        orders.add(SellerOrderReport.builder()
                                .product(product)
                                .platformProductId(buildPlatformProductId(seed, platform, cycle, pairIndex, sequence))
                                .platformName(platform)
                                .amount(resolveAmount(seed.category(), combinationIndex, cycle))
                                .deliveryStatus(statusPair.deliveryStatus())
                                .paymentStatus(resolvePaymentStatus(platform, statusPair.paymentStatus()))
                                .orderDate(resolveOrderDate(combinationIndex, cycle, pairIndex, returnMeta.isDefect()))
                                .returnReason(returnMeta.reason())
                                .isDefect(returnMeta.isDefect())
                                .createdAt(timestamp)
                                .updatedAt(timestamp)
                                .build());
                    }
                }
            }
        }

        return orders;
    }

    /**
     * PENDING_AT_PLATFORM only applies to marketplace platforms that hold seller payouts.
     * Own-website orders are paid directly to the seller, so that status is never used.
     */
    private PaymentStatus resolvePaymentStatus(PlatformName platform, PaymentStatus paymentStatus) {
        if (platform == PlatformName.OWN_WEBSITE && paymentStatus == PaymentStatus.PENDING_AT_PLATFORM) {
            return PaymentStatus.RECEIVED;
        }
        return paymentStatus;
    }

    private String buildPlatformProductId(
            ProductSeed seed,
            PlatformName platform,
            int cycle,
            int pairIndex,
            int sequence) {
        return seed.idPrefix() + "_" + seed.code() + "_" + platform.name().substring(0, 2)
                + "C" + cycle + "P" + pairIndex + "_" + sequence;
    }

    private LocalDate resolveOrderDate(int combinationIndex, int cycle, int pairIndex, boolean isDefect) {
        // Pin a slice of defect orders onto last Mon/Tue/Wed so weekday defect demos have data.
        if (isDefect && combinationIndex % 11 == 0) {
            LocalDate lastMonday = LocalDate.now()
                    .with(TemporalAdjusters.previous(DayOfWeek.MONDAY));
            return lastMonday.plusDays(combinationIndex % 3);
        }
        int dayOffset = (combinationIndex % ORDER_SPAN_DAYS) + (cycle * 45) + (pairIndex * 3);
        // Anchor sample orders to the recent past so "last 7 days" queries always return data.
        return LocalDate.now().minusDays(dayOffset % ORDER_SPAN_DAYS);
    }

    private BigDecimal resolveAmount(ProductCategory category, int index, int cycle) {
        long cyclePremium = cycle * 500L;
        if (category == ProductCategory.MOBILE_ACCESSORY) {
            return BigDecimal.valueOf(799 + (index % 60) * 175L + cyclePremium);
        }
        return BigDecimal.valueOf(18999L + (index % 80) * 1750L + cyclePremium);
    }

    private ReturnMeta resolveReturnMeta(DeliveryStatus deliveryStatus, int index) {
        if (deliveryStatus == DeliveryStatus.DELIVERED
                || deliveryStatus == DeliveryStatus.IN_TRANSIT) {
            return new ReturnMeta(null, false);
        }
        // Most returns are defects; every 4th return is a non-defect reason.
        if (index % 4 == 0) {
            return new ReturnMeta(NON_DEFECT_REASONS.get(index % NON_DEFECT_REASONS.size()), false);
        }
        return new ReturnMeta(DEFECT_REASONS.get(index % DEFECT_REASONS.size()), true);
    }

    private record ReturnMeta(String reason, boolean isDefect) {
    }

    private record ProductSeed(
            String name,
            String brand,
            ProductCategory category,
            String idPrefix,
            String code) {
    }

    private record StatusPair(DeliveryStatus deliveryStatus, PaymentStatus paymentStatus) {
    }
}
