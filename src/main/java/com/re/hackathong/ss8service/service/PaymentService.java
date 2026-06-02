package com.re.hackathong.ss8service.service;

import com.re.hackathong.ss8service.annotation.RequireManagerApproval;
import com.re.hackathong.ss8service.annotation.RequireOtp;
import com.re.hackathong.ss8service.entity.Transaction;
import com.re.hackathong.ss8service.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final TransactionRepository repository;

    public Transaction processDomesticPayment(
            Double amount,
            String currency) {

        Transaction tx = new Transaction();

        tx.setAmount(amount);
        tx.setCurrency(currency);
        tx.setType("DOMESTIC");

        return repository.save(tx);
    }

    @RequireOtp
    public Transaction processInternationalPayment(
            Double amount,
            String currency) {

        Transaction tx = new Transaction();

        tx.setAmount(amount);
        tx.setCurrency(currency);
        tx.setType("INTERNATIONAL");

        return repository.save(tx);
    }

    @RequireManagerApproval
    public Transaction processRefund(
            String transactionCode,
            Double amount) {

        Transaction tx = new Transaction();

        tx.setTransactionCode(transactionCode);
        tx.setAmount(amount);
        tx.setType("REFUND");

        return repository.save(tx);
    }
}