package com.klef.fsad.exam.service;

import java.util.List;
import com.klef.fsad.exam.model.Payment;

public interface PaymentService
{
    public Payment addPayment(Payment payment);
    public List<Payment> getAllPayments();
}