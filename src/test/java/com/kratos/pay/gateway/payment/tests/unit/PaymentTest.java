package com.kratos.pay.gateway.payment.tests.unit;

import com.kratos.pay.gateway.payment.application.createPayment.CreatePaymentCommand;
import com.kratos.pay.gateway.payment.application.createPayment.CreatePaymentHandler;
import com.kratos.pay.gateway.payment.domain.Payment;
import com.kratos.pay.gateway.payment.domain.repository.PaymentRepository;
import com.kratos.pay.gateway.payment.domain.vo.Money;
import com.kratos.pay.gateway.payment.repositories.InMemoryPaymentRepository;
import com.kratos.pay.gateway.shared.vo.Id;
import com.kratos.pay.gateway.shared.vo.PhoneNumber;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PaymentTest {
    private InMemoryPaymentRepository paymentRepository = new InMemoryPaymentRepository();

    @Test
    void ShouldCanCreatedPayment(){
        CreatePaymentCommand createPaymentCommand = new CreatePaymentCommand("001", "01", "690677745", 5000);
        CreatePaymentHandler handler = new CreatePaymentHandler(paymentRepository);
        var response = handler.handle(createPaymentCommand);

        assertEquals(response.id(), "001");
        assertTrue(paymentRepository.ofId("001").isPresent());
    }
}
