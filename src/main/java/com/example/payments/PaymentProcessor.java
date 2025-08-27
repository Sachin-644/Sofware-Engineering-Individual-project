package com.example.payments;

/**
 * Handles execution of payments using a provided payment method.
 */
public class PaymentProcessor {

    /**
     * Processes a payment with the given method and amount.
     *
     * @param method payment method
     * @param amount amount to pay
     * @return receipt of the payment
     */
    public Receipt pay(final PaymentMethod method, final double amount) {
        return method.process(amount);
    }
}
