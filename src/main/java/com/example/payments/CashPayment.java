package com.example.payments;

/**
 * Simulates a cash payment method.
 */
public class CashPayment extends AbstractPayment {

    @Override
    protected Receipt doProcess(final double amount) {
        return new Receipt(amount, true, "Cash received");
    }
}
