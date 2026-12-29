package com.example.billing.externallibrary;

// Processes payments using a credit card.
public class CreditCardProcessor implements PaymentProcessor {
	
	// Processes the payment and returns success status.
	public boolean process() {
		return true;
	}
}
