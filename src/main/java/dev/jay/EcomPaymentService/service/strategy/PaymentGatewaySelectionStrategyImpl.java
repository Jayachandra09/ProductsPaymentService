package dev.jay.EcomPaymentService.service.strategy;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class PaymentGatewaySelectionStrategyImpl implements PaymentGatewaySelectionStrategy{
    @Override
    public int paymentGatewaySelection() {
        Random rand = new Random();
        int min = 1;
        int max = 10;
//        It will generate a random value from 1 to 10
        int randomGatewayValue = rand.nextInt((max-min)+1)+min;

        if (randomGatewayValue < 7) {
            return 1;
        } else {
            return 2;
        }
    }
}
