package com.seller.maintinance.util;

import com.seller.maintinance.dto.request.SellerReportSearchRequest;
import com.seller.maintinance.exception.InvalidDateRangeException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public final class DateRangeValidator {

    private DateRangeValidator() {
    }

    public static void validateDateRange(LocalDate fromDate, LocalDate toDate) {
        if (fromDate == null || toDate == null) {
            throw new InvalidDateRangeException("fromDate and toDate are mandatory");
        }
        if (toDate.isBefore(fromDate)) {
            throw new InvalidDateRangeException("toDate must be on or after fromDate");
        }
        // Same-day ranges are valid (e.g. "last Monday" => fromDate == toDate).
        long daysBetween = ChronoUnit.DAYS.between(fromDate, toDate);
        if (daysBetween < 0) {
            throw new InvalidDateRangeException("Date range is invalid");
        }
    }

    public static void validateDateRange(SellerReportSearchRequest request) {
        validateDateRange(request.getFromDate(), request.getToDate());
    }
}
