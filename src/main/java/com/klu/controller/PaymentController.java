package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Payment;
import com.klu.service.PaymentService;

@RestController
@RequestMapping("/payments")
@CrossOrigin
public class PaymentController 
{
    @Autowired
    private PaymentService service;

    @PostMapping
    public Payment addPayment(@RequestBody Payment payment)
    {
        return service.addPayment(payment);
    }

    @GetMapping
    public List<Payment> getAllPayments()
    {
        return service.getAllPayments();
    }

    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id)
    {
        return service.getPaymentById(id);
    }

    @PutMapping("/{id}")
    public Payment updatePayment(@PathVariable Long id, @RequestBody Payment payment)
    {
        return service.updatePayment(id, payment);
    }

    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable Long id)
    {
        service.deletePayment(id);
        return "Deleted Successfully";
    }
}