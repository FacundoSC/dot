package dop;

import dop.sealedTypes.CreditCard;
import dop.sealedTypes.PayPal;
import dop.sealedTypes.PaymentFactory;
import dop.sealedTypes.PaymentMethod;

public class PatternMatchingTest {

    static void main() {
        PaymentMethod paymentMethod = new CreditCard("1234567890", "08/30", "345");
        PaymentMethod paymentMethod2 = new PayPal("cordobafacu@gmail.com");
        PaymentFactory  factory = new PaymentFactory();
        factory.processPaymentWithSwitchAndRecord(paymentMethod2);

    }
}
