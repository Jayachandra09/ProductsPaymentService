package dev.jay.EcomPaymentService.service;

import com.razorpay.RazorpayException;
import dev.jay.EcomPaymentService.dto.PaymentResponse;

public interface PaymentService {
    String doPayment(String email,
                              String phone,
                              Long amount,
                              String orderId
    ) throws RazorpayException;
}
