package com.example.demo.controller;

import com.example.demo.service.PayPalService;
import com.paypal.api.payments.Links;
import com.paypal.api.payments.Payer;
import com.paypal.api.payments.Payment;
import com.paypal.base.rest.PayPalRESTException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@CrossOrigin("*")
public class PayPalController {
    @Autowired
    private PayPalService payPalService;
    private static final String SUCCESS_URL="http://localhost:8080/payments/success";
    private static final String CANCEL_URL="http://localhost:8080/payments/cancel";
    @PostMapping("/pay")
    public String makePayment(@RequestParam double amount){
        try {
            Payment payment = payPalService.createPayment(
                    amount, "USD", "paypal", "sale", "payment description", CANCEL_URL, SUCCESS_URL);
            for (Links links : payment.getLinks()) {
                if (links.getRel().equals("approval_url")) {
                    return "redirect to: " + links.getHref();
                }
            }
        }catch (PayPalRESTException ex){
            throw new RuntimeException(ex);
        }
        return "error processing the payment";
    }
    @GetMapping("/success")
    public String paymentSuccess(@RequestParam("paymentId") String paymentId,@RequestParam("payerId") String payerId) {
        try {
            Payment payment = payPalService.execute(paymentId, payerId);
        if (payment.getState().equals("approved")) {
            return " payment is successfully done";
        }
    }catch(PayPalRESTException ex){
            throw new RuntimeException(ex);
        }
        return "payment failed";

    }

}
