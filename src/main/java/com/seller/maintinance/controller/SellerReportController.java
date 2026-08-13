package com.seller.maintinance.controller;

import com.seller.maintinance.dto.request.SellerReportSearchRequest;
import com.seller.maintinance.dto.response.PaginatedReportResponse;
import com.seller.maintinance.enums.DeliveryStatus;
import com.seller.maintinance.enums.PaymentStatus;
import com.seller.maintinance.enums.PlatformName;
import com.seller.maintinance.service.SellerReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/seller")
@RequiredArgsConstructor
@Validated
@Tag(name = "Seller Reports", description = "Search and retrieve seller order reports across online platforms")
public class SellerReportController {

    private final SellerReportService sellerReportService;

    @Operation(
            summary = "Get seller order report",
            description = """
                    Fetches paginated order reports grouped by product. Results include platform-level details \
                    whose orderDate falls within the inclusive fromDate-toDate range. Optional filters can be \
                    combined in any permutation; omitted filters default to all values.""")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Report fetched successfully",
                    content = @Content(schema = @Schema(implementation = PaginatedReportResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid search parameters or date range")
    })
    @GetMapping("/getReport")
    public ResponseEntity<PaginatedReportResponse> getReport(
            @Parameter(description = "Product name partial match (optional)")
            @RequestParam(required = false) String productName,
            @Parameter(description = "Sales platform (optional)")
            @RequestParam(required = false) PlatformName platformName,
            @Parameter(description = "Search start date (mandatory, inclusive)", example = "2026-01-01", required = true)
            @RequestParam @NotNull(message = "fromDate is mandatory")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @Parameter(description = "Search end date (mandatory, inclusive)", example = "2026-01-31", required = true)
            @RequestParam @NotNull(message = "toDate is mandatory")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @Parameter(description = "Delivery status filter (optional)")
            @RequestParam(required = false) DeliveryStatus deliveryStatus,
            @Parameter(description = "Payment status filter (optional)")
            @RequestParam(required = false) PaymentStatus paymentStatus,
            @Parameter(description = "Defect products only when true; non-defect when false (optional)")
            @RequestParam(required = false) Boolean isDefect,
            @Parameter(description = "Page number (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (default 50)", example = "50")
            @RequestParam(defaultValue = "50") int size) {

        SellerReportSearchRequest request = SellerReportSearchRequest.builder()
                .productName(productName)
                .platformName(platformName)
                .fromDate(fromDate)
                .toDate(toDate)
                .deliveryStatus(deliveryStatus)
                .paymentStatus(paymentStatus)
                .isDefect(isDefect)
                .page(page)
                .size(size)
                .build();

        return ResponseEntity.ok(sellerReportService.getReport(request));
    }
}
