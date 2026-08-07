package com.seller.maintinance.repository;

import com.seller.maintinance.entity.SellerOrderReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SellerOrderReportRepository extends JpaRepository<SellerOrderReport, Long>,
        JpaSpecificationExecutor<SellerOrderReport> {
}
