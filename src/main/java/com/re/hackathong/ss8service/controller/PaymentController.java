package com.re.hackathong.ss8service.controller;

import com.re.hackathong.ss8service.dto.PaymentRequest;
import com.re.hackathong.ss8service.dto.RefundRequest;
import com.re.hackathong.ss8service.entity.Transaction;
import com.re.hackathong.ss8service.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public Transaction domestic(
            @Valid
            @RequestBody
            PaymentRequest request){

        return paymentService
                .processDomesticPayment(
                        request.getAmount(),
                        request.getCurrency());
    }

    @PostMapping("/international")
    public Transaction international(
            @Valid
            @RequestBody
            PaymentRequest request){

        return paymentService
                .processInternationalPayment(
                        request.getAmount(),
                        request.getCurrency());
    }

    @PostMapping("/refund")
    public Transaction refund(
            @Valid
            @RequestBody
            RefundRequest request){

        return paymentService
                .processRefund(
                        request.getTransactionCode(),
                        request.getAmount());
    }
}