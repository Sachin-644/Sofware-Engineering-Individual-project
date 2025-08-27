package com.example.payments;

/**
 * Simulates a UPI payment method.
 */
public class UpiPayment extends AbstractPayment {

    @Override
    protected Receipt doProcess(final double amount) {
        return new Receipt(amount, true, "UPI success");
    }
}
