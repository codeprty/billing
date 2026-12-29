package com.example.billing.externallibrary;


public class PaymentProcessorFactory {

	private final GooglePayProcessor gpayProcessor = new GooglePayProcessor();
	private final CreditCardProcessor cardProcessor = new CreditCardProcessor();

    // Returns the appropriate payment processor based on the payment mode.
    public PaymentProcessor getPaymentProcessor(String paymentMode) {
        if ("gpay".equalsIgnoreCase(paymentMode)) {
            return gpayProcessor;
        } else if ("credit_card".equalsIgnoreCase(paymentMode)) {
            return cardProcessor;
        } else {
            return null;
        }
    }
}
