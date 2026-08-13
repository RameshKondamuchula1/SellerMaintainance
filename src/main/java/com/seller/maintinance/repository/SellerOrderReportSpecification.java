package com.seller.maintinance.repository;

import com.seller.maintinance.dto.request.SellerReportSearchRequest;
import com.seller.maintinance.entity.SellerOrderReport;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public final class SellerOrderReportSpecification {

    private SellerOrderReportSpecification() {
    }

    public static Specification<SellerOrderReport> buildSpecification(SellerReportSearchRequest request) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            var productJoin = root.join("product", JoinType.INNER);

            predicates.add(criteriaBuilder.between(
                    root.get("orderDate"),
                    request.getFromDate(),
                    request.getToDate()));

            if (StringUtils.hasText(request.getProductName())) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(productJoin.get("productName")),
                        "%" + request.getProductName().trim().toLowerCase() + "%"));
            }

            if (request.getPlatformName() != null) {
                predicates.add(criteriaBuilder.equal(root.get("platformName"), request.getPlatformName()));
            }

            if (request.getDeliveryStatus() != null) {
                predicates.add(criteriaBuilder.equal(root.get("deliveryStatus"), request.getDeliveryStatus()));
            }

            if (request.getPaymentStatus() != null) {
                predicates.add(criteriaBuilder.equal(root.get("paymentStatus"), request.getPaymentStatus()));
            }

            if (request.getIsDefect() != null) {
                predicates.add(criteriaBuilder.equal(root.get("isDefect"), request.getIsDefect()));
            }

            query.distinct(true);
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
