package com.example.payments;

/**
 * Simulates a credit card payment method.
 */
public class CreditCardPayment extends AbstractPayment {

    @Override
    protected Receipt doProcess(final double amount) {
        return new Receipt(amount, true, "CreditCard approved");
    }
}
