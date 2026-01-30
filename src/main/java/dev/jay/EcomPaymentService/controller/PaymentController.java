package dev.jay.EcomPaymentService.controller;

import com.razorpay.RazorpayException;
import dev.jay.EcomPaymentService.dto.InitiatePaymentRequestDto;
import dev.jay.EcomPaymentService.dto.PaymentResponse;
import dev.jay.EcomPaymentService.service.PaymentService;
import dev.jay.EcomPaymentService.service.strategy.PaymentGatewaySelectionStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class PaymentController {
//    @Autowired // Field injection
    private PaymentService razorpayPaymentService;
    private PaymentService stripePaymentService;
    private PaymentGatewaySelectionStrategy paymentGatewaySelectionStrategy;

//    Constructor injection instead of AutoWired
//    This is for single now I'm changing to add both payment services
        public PaymentController(
                @Qualifier("razorpay") PaymentService razorpayPaymentService,
                @Qualifier("stripe") PaymentService stripePaymentService,
                PaymentGatewaySelectionStrategy paymentGatewaySelectionStrategy
        ) {
        this.razorpayPaymentService = razorpayPaymentService;
        this.stripePaymentService = stripePaymentService;
        this.paymentGatewaySelectionStrategy = paymentGatewaySelectionStrategy;
    }


    @PostMapping("/payment")
    public String initiatePayment(@RequestBody InitiatePaymentRequestDto requestDto) throws RazorpayException {
            int paymentGatewayOption = choosePaymentGateway();
            switch (paymentGatewayOption) {
                case 1: return razorpayPaymentService.doPayment(requestDto.getEmail(),
                        requestDto.getPhoneNumber(),
                        requestDto.getAmount(),
                        requestDto.getOrderId()
                );
                case 2: return stripePaymentService.doPayment(requestDto.getEmail(),
                        requestDto.getPhoneNumber(),
                        requestDto.getAmount(),
                        requestDto.getOrderId()
                );
            }
            return null;
    }

//    I want to make 70% of my payment gateways to razorpay and 30% to stripe
    private int choosePaymentGateway() {
        return paymentGatewaySelectionStrategy.paymentGatewaySelection();
    }
}
