package com.prep.loans;

import java.math.BigDecimal;
import java.util.List;

/**
 * One mortgage application. A record: fields are read with id(), amount(), ltv() ... (no "get").
 */
public record Loan(
        String id,
        List<String> borrowers,   // one or more borrower names
        String state,             // US state or Canadian province code
        Product product,
        BigDecimal amount,        // loan amount in dollars
        double ltv,               // loan-to-value in percent, e.g. 85.0
        int creditScore,
        Status status) {

    public enum Product { CONV, FHA, VA, JUMBO }

    public enum Status { APPLIED, APPROVED, DECLINED, WITHDRAWN }
}
