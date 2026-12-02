package com.prep.loans;

import java.util.List;

/** Smoke test: run this first. It should print 20 loans. */
public class Main {
    public static void main(String[] args) {
        List<Loan> loans = SampleData.loans();
        System.out.println("Loaded " + loans.size() + " loans");
        for (Loan loan : loans) {
            System.out.println(loan.id() + " " + loan.state() + " " + loan.product() + " " + loan.amount());
        }
    }
}
