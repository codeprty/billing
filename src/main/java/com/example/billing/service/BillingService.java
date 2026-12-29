package com.example.billing.service;

import org.springframework.stereotype.Service;

import com.example.billing.externallibrary.PaymentProcessor;
import com.example.billing.externallibrary.PaymentProcessorFactory;

// Marks this class as a service component for handling payments.
@Service
public class BillingService {

	// Dependency on PaymentProcessorFactory to retrieve the correct payment processor.
    private final PaymentProcessorFactory paymentProcessorFactory;

    // Constructor-based dependency injection for PaymentProcessorFactory.
    public BillingService(PaymentProcessorFactory paymentProcessorFactory) {
        this.paymentProcessorFactory = paymentProcessorFactory;
    }

    // Processes a payment using the specified payment mode.
    public boolean completePayment(String paymentMode) {
        PaymentProcessor processor = paymentProcessorFactory.getPaymentProcessor(paymentMode);
        if (processor == null) {
            return false; // Returns false if the provided payment mode is invalid.
        }
        return processor.process();
    }
}
