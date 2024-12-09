package com.example.demo.transaction;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepo transactionRepo;

    TransactionServiceImpl(TransactionRepo transactionRepo) {
        this.transactionRepo = transactionRepo;
    }

    @Override
    public ResponseEntity<Transaction> addRecord(Transaction transaction) {
//        return transactionRepo.save(transaction);
        return new ResponseEntity<>(transactionRepo.save(transaction), HttpStatus.OK);

    }

    @Override
    public Transaction readRecord(int id) {
        return transactionRepo.findById(id).orElseThrow();
    }

    @Override
    public Transaction updateRecord(int id, Transaction transaction) {
        Transaction acc = transactionRepo.findById(id).orElseThrow();
        acc.setBook(transaction.getBook());
        acc.setUser(transaction.getUser());
        return transactionRepo.save(acc);
    }

    @Override
    public void deleteRecord(int id) {
        transactionRepo.deleteById(id);
    }

    @Override
    public List<Transaction> getAllRecords() {
        return transactionRepo.findAll();
    }


}
