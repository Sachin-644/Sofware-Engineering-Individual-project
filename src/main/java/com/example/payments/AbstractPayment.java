package com.example.payments;

/**
 * Base class for payment implementations enforcing rules.
 */
public abstract class AbstractPayment implements PaymentMethod {

    @Override
    public final Receipt process(final double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be non-negative");
        }
        final Receipt receipt = doProcess(amount);
        if (receipt == null) {
            throw new IllegalStateException("Receipt must not be null");
        }
        return receipt;
    }

    /**
     * Performs the actual processing for a payment implementation.
     *
     * @param amount the amount to process
     * @return receipt of the transaction
     */
    protected abstract Receipt doProcess(double amount);
}
