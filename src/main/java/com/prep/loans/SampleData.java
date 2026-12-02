package com.prep.loans;

import com.prep.loans.Loan.Product;
import com.prep.loans.Loan.Status;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** 20 sample loans used by every exercise. loans() returns a NEW modifiable list each time. */
public final class SampleData {

    /** Practice value only, not a real agency limit. */
    public static final BigDecimal JUMBO_LIMIT = new BigDecimal("800000");

    private SampleData() {}

    public static List<Loan> loans() {
        return new ArrayList<>(List.of(
                loan("L-101", List.of("Asha Rao"), "TX", Product.CONV, "320000", 80.0, 742, Status.APPROVED),
                loan("L-102", List.of("John Miller", "Emma Miller"), "CA", Product.JUMBO, "1250000", 75.0, 781, Status.APPROVED),
                loan("L-103", List.of("Ravi Kumar"), "NY", Product.FHA, "410000", 96.5, 612, Status.APPLIED),
                loan("L-104", List.of("Maria Lopez"), "TX", Product.VA, "295000", 100.0, 668, Status.APPROVED),
                loan("L-105", List.of("Liam Chen"), "ON", Product.CONV, "560000", 90.0, 705, Status.APPLIED),
                loan("L-106", List.of("Sara Ahmed", "Omar Ahmed"), "BC", Product.CONV, "780000", 65.0, 790, Status.APPROVED),
                loan("L-107", List.of("David Brown"), "FL", Product.FHA, "230000", 96.5, 581, Status.DECLINED),
                loan("L-108", List.of("Priya Nair"), "CA", Product.JUMBO, "980000", 85.0, 699, Status.APPLIED),
                loan("L-109", List.of("Noah Wilson"), "NY", Product.CONV, "150000", 95.0, 640, Status.WITHDRAWN),
                loan("L-110", List.of("Emma Miller"), "TX", Product.CONV, "275000", 78.5, 758, Status.APPROVED),
                loan("L-111", List.of("Kevin Tran"), "ON", Product.CONV, "430000", 80.0, 615, Status.DECLINED),
                loan("L-112", List.of("Fatima Khan"), "FL", Product.VA, "350000", 100.0, 720, Status.APPLIED),
                loan("L-113", List.of("Lucas Martin", "Chloe Martin"), "BC", Product.CONV, "690000", 88.0, 733, Status.APPROVED),
                loan("L-114", List.of("Arjun Mehta"), "CA", Product.FHA, "520000", 96.5, 598, Status.APPLIED),
                loan("L-115", List.of("Grace Lee"), "NY", Product.JUMBO, "2100000", 60.0, 802, Status.APPROVED),
                loan("L-116", List.of("Ravi Kumar"), "TX", Product.CONV, "185000", 70.0, 685, Status.WITHDRAWN),
                loan("L-117", List.of("Olivia Scott"), "FL", Product.CONV, "405000", 82.0, 664, Status.APPLIED),
                loan("L-118", List.of("Ethan Clark"), "ON", Product.CONV, "615000", 79.0, 771, Status.APPROVED),
                loan("L-119", List.of("Meera Iyer", "Vikram Iyer"), "CA", Product.JUMBO, "860000", 92.0, 712, Status.DECLINED),
                loan("L-120", List.of("Daniel Young"), "TX", Product.FHA, "260000", 96.5, 633, Status.APPROVED)
        ));
    }

    private static Loan loan(String id, List<String> borrowers, String state, Product product,
                             String amount, double ltv, int score, Status status) {
        return new Loan(id, borrowers, state, product, new BigDecimal(amount), ltv, score, status);
    }
}
