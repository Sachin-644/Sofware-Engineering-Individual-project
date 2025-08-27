package com.example.payments;

/**
 * Defines a contract for all payment methods.
 */
public interface PaymentMethod {

    /**
     * Processes the given amount and returns a receipt.
     *
     * @param amount the amount to be processed (non-negative)
     * @return a receipt object with result details
     */
    Receipt process(double amount);
}
