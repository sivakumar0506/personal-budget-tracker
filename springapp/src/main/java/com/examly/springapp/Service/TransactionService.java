package com.examly.springapp.Service;

import com.examly.springapp.Entity.TransactionEntity;
import com.examly.springapp.Repo.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepo repo;

    public List<TransactionEntity> getAll() { return repo.findAll(); }
    public TransactionEntity getById(Long id) { return repo.findById(id).orElseThrow(); }
    public TransactionEntity add(TransactionEntity tx) { 
        // auto set transactionType if not provided
        if (tx.getTransactionType() == null) {
        throw new RuntimeException("Transaction type must be provided");
        }
        return repo.save(tx);
     }
     public List<TransactionEntity> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }
    public TransactionEntity update(Long id, TransactionEntity tx) {
        return repo.findById(id).map(existing -> {
            existing.setAmount(tx.getAmount());
            existing.setTransactionType(tx.getTransactionType());
            existing.setCategory(tx.getCategory());
            existing.setDescription(tx.getDescription());
            existing.setTransactionDate(tx.getTransactionDate());
            existing.setPaymentMethod(tx.getPaymentMethod());
            existing.setIsRecurring(tx.getIsRecurring());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Transaction not found"));
    }
    public String delete(Long id) 
    {
        if (repo.existsById(id))
        {
            repo.deleteById(id);
            return "deleted successfully "+id;
        }
        else
        {
            return "transaction not found";
        }
    }
}
