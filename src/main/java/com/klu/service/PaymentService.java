package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Payment;
import com.klu.repository.PaymentRepository;

@Service
public class PaymentService 
{
    @Autowired
    private PaymentRepository repo;

    public Payment addPayment(Payment payment)
    {
        return repo.save(payment);
    }

    public List<Payment> getAllPayments()
    {
        return repo.findAll();
    }

    public Payment getPaymentById(Long id)
    {
        return repo.findById(id).orElse(null);
    }

    public Payment updatePayment(Long id, Payment payment)
    {
        Payment existing = repo.findById(id).orElse(null);

        if(existing != null)
        {
            existing.setUserId(payment.getUserId());
            existing.setUserName(payment.getUserName());
            existing.setAmount(payment.getAmount());
            existing.setPaymentDate(payment.getPaymentDate());
            existing.setPaymentMethod(payment.getPaymentMethod());
            existing.setStatus(payment.getStatus());

            return repo.save(existing);
        }
        return null;
    }

    public void deletePayment(Long id)
    {
        repo.deleteById(id);
    }
}