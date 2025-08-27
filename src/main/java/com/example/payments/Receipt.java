package com.example.payments;

/**
 * Immutable receipt returned after a payment process.
 */
public final class Receipt {

    /** The transaction amount. */
    private final double amount;

    /** Whether the payment succeeded. */
    private final boolean success;

    /** Additional status message. */
    private final String message;

    /**
     * Constructs a new receipt.
     *
     * @param amountValue transaction amount
     * @param successFlag success status
     * @param messageText descriptive message
     */
    public Receipt(final double amountValue, final boolean successFlag, final String messageText) {
        this.amount = amountValue;
        this.success = successFlag;
        this.message = messageText;
    }

    /**
     * Gets the transaction amount.
     *
     * @return the amount
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Whether the payment succeeded.
     *
     * @return true if successful
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * Gets the message.
     *
     * @return message string
     */
    public String getMessage() {
        return message;
    }
}
