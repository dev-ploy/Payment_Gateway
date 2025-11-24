package com.example.demo.service;

import com.paypal.api.payments.*;
import com.paypal.base.rest.APIContext;
import com.paypal.base.rest.PayPalRESTException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PayPalService {
    @Autowired
    private APIContext apiContext;
    public Payment createPayment(Double total,String currency,String method,String intent,String description,String cancelUrl,String successUrl) throws PayPalRESTException {
        Amount amt=new Amount();
        amt.setCurrency(currency);
        amt.setTotal(String.format("%.2f",total));
        //transaction object
        Transaction transaction=new Transaction();
        transaction.setDescription(description);
        transaction.setAmount(amt);
        List<Transaction> transactions=new ArrayList<>();
        transactions.add(transaction);
        //Payer
        Payer payer=new Payer();
        payer.setPaymentMethod(method.toUpperCase());
        Payment payment=new Payment();
        payment.setIntent(intent);
        payment.setPayer(payer);
        payment.setTransactions(transactions);
        RedirectUrls redirectUrls=new RedirectUrls();
        redirectUrls.setCancelUrl(cancelUrl);
        redirectUrls.setReturnUrl(successUrl);
        payment.setRedirectUrls(redirectUrls);
        return payment.create(apiContext);
    }
    //execute payments
    public Payment execute(String paymentId,String payerId) throws PayPalRESTException {
        Payment payment=new Payment();
        payment.setId(paymentId);
        PaymentExecution paymentExecution=new PaymentExecution();
        paymentExecution.setPayerId(payerId);
        return payment.execute(apiContext,paymentExecution);
    }
}
