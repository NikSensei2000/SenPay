package com.senpay.transaction_service.service;


import com.senpay.transaction_service.entity.Transaction;

import java.util.List;


public interface TransactionService {

    Transaction createTransaction(Transaction transaction);
    List<Transaction> getAllTransactions();
}
