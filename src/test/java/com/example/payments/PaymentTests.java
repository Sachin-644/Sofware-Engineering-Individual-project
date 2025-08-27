package com.example.payments;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentTests {

    private PaymentMethod[] all() {
        return new PaymentMethod[] {
            new CreditCardPayment(), new UpiPayment(), new CashPayment()
        };
    }

    @Test
    void allImplementationsAreSubstitutable() {
        PaymentProcessor processor = new PaymentProcessor();
        for (PaymentMethod m : all()) {
            Receipt r = processor.pay(m, 199.99);
            assertNotNull(r);
            assertTrue(r.isSuccess());
            assertEquals(199.99, r.getAmount());
            assertTrue(r.getMessage().length() > 0);
        }
    }

    @Test
    void negativeAmountsAreRejectedConsistently() {
        for (PaymentMethod m : all()) {
            assertThrows(IllegalArgumentException.class, () -> m.process(-1));
        }
    }

    @Test
    void contractPostconditionsHold() {
        for (PaymentMethod m : all()) {
            Receipt r = m.process(0);
            assertNotNull(r);
            assertTrue(r.isSuccess());
            assertEquals(0, r.getAmount());
        }
    }
}
