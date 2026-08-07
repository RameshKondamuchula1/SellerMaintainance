package com.seller.maintinance.service;

import com.seller.maintinance.dto.request.SellerReportSearchRequest;
import com.seller.maintinance.dto.response.PaginatedReportResponse;
import com.seller.maintinance.entity.SellerOrderReport;
import com.seller.maintinance.repository.SellerOrderReportRepository;
import com.seller.maintinance.repository.SellerOrderReportSpecification;
import com.seller.maintinance.util.DateRangeValidator;
import com.seller.maintinance.util.ReportMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SellerReportService {

    private final SellerOrderReportRepository sellerOrderReportRepository;

    @Value("${seller.report.pagination.default-page-size:50}")
    private int defaultPageSize;

    @Transactional(readOnly = true)
    public PaginatedReportResponse getReport(SellerReportSearchRequest request) {
        DateRangeValidator.validateDateRange(request);

        int pageSize = request.getSize() > 0 ? request.getSize() : defaultPageSize;
        int pageNumber = Math.max(request.getPage(), 0);

        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.DESC, "orderDate").and(Sort.by("id")));

        Page<SellerOrderReport> reportPage = sellerOrderReportRepository.findAll(
                SellerOrderReportSpecification.buildSpecification(request),
                pageable);

        return PaginatedReportResponse.builder()
                .products(ReportMapper.groupByProduct(reportPage.getContent()))
                .page(reportPage.getNumber())
                .size(reportPage.getSize())
                .totalElements(reportPage.getTotalElements())
                .totalPages(reportPage.getTotalPages())
                .build();
    }
}
