package com.example.billing.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.billing.externallibrary.PaymentProcessorFactory;

// Marks this class as a configuration class for Spring-managed beans.
@Configuration
public class PaymentConfig {

	@Bean
	public PaymentProcessorFactory paymentProcessorFactory() {
	    return new PaymentProcessorFactory();
	}
}
