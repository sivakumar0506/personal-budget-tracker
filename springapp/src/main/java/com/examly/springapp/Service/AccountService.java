package com.examly.springapp.Service;

import com.examly.springapp.Entity.AccountEntity;
import com.examly.springapp.Repo.AccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepo repo;

    public List<AccountEntity> getAll() { return repo.findAll(); }
    public AccountEntity getById(Long id) { return repo.findById(id).orElseThrow(); }
    public AccountEntity add(AccountEntity account) { return repo.save(account); }
    public AccountEntity update(Long id, AccountEntity account) {
        return repo.findById(id).map(existing -> {
            existing.setAccountName(account.getAccountName());
            existing.setAccountType(account.getAccountType());
            existing.setBalance(account.getBalance());
            existing.setCurrency(account.getCurrency());
            existing.setIsActive(account.getIsActive());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Account not found"));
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
            return "user not found";
        }
    }
}
