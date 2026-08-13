package com.seller.maintinance.entity;

import com.seller.maintinance.enums.DeliveryStatus;
import com.seller.maintinance.enums.PaymentStatus;
import com.seller.maintinance.enums.PlatformName;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "seller_order_report")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerOrderReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "catalog_product_id", nullable = false)
    private Product product;

    @Column(name = "platform_product_id", nullable = false, unique = true, length = 50)
    private String platformProductId;

    @Enumerated(EnumType.STRING)
    @Column(name = "platform_name", nullable = false, length = 50)
    private PlatformName platformName;

    @Column(name = "amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_status", nullable = false, length = 50)
    private DeliveryStatus deliveryStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false, length = 50)
    private PaymentStatus paymentStatus;

    @Column(name = "order_date", nullable = false)
    private LocalDate orderDate;

    @Column(name = "return_reason", length = 500)
    private String returnReason;

    /**
     * True when the return/complaint is a product defect (damage, missing item, not working, etc.).
     * False for non-defect reasons such as changed mind, duplicate, or wrong order placed.
     */
    @Column(name = "is_defect", nullable = false)
    @Builder.Default
    private boolean isDefect = false;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
