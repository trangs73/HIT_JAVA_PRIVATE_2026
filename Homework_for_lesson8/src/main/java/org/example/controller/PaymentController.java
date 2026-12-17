package org.example.controller;

import org.example.service.PaymentService;
import org.example.service.impl.BankPaymentService;
import org.example.service.impl.MomoPaymentService;

public class PaymentController {
    private PaymentService paymentService;

    public String pay(String orderId, int method) {
        if (method == 1) {
            paymentService = new MomoPaymentService();
        } else if (method == 2) {
            paymentService = new BankPaymentService();
        } else {
            return "Lựa chọn không hợp lệ!";
        }
        return paymentService.pay(orderId);
    }
}
