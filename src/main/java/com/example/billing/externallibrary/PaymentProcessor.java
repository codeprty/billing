package com.example.billing.externallibrary;

// Defines a contract for payment processing implementations.
public interface PaymentProcessor {
	
	// Processes the payment and returns success status.
	boolean process();
}
