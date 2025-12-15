package com.collegeMangementSystem.collegeMangementSystem.Service;

import com.collegeMangementSystem.collegeMangementSystem.DTO.Account.Dto.AccountRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.Account.Dto.AccountResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.BankDto.BankResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.DeparmentDto.DepartmentRequest;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Account;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Bank;
import com.collegeMangementSystem.collegeMangementSystem.Entity.College;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Department;
import com.collegeMangementSystem.collegeMangementSystem.Repository.AccountRepository;
import com.collegeMangementSystem.collegeMangementSystem.Repository.BankRepository;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.Collections;
import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private BankRepository bankRepository;


    public Account addAccount(Account account, int id) {
        return accountRepository.save(account);
    }

    public List<Account> AllAccount() {
        return accountRepository.findAll();
    }


    public String deleteaccount(Long id) {
        accountRepository.deleteById(id);
        return "Account Deleted Successfully";
    }

    public Account updateAccount(Long id) {
        Account account1 = accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account Not Found"));
        account1.setId(account1.getId());
        account1.setUsername(account1.getUsername());
        account1.setPassword(account1.getPassword());
        account1.setEmail(account1.getEmail());
        return accountRepository.save(account1);
    }

    public Account getAccount(Long id) {
        return accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account Not Found"));
    }

    public Account createAccount(AccountRequest accountRequest) {
        Account account = new Account();
        account.setId(accountRequest.getId());
        account.setUsername(accountRequest.getUsername());
        account.setPassword(accountRequest.getPassword());
        account.setEmail(accountRequest.getEmail());
        return accountRepository.save(account);
    }

    public List<AccountResponsed> getAllAccount() {
        List<Account> accounts = accountRepository.findAll();

        return accounts.stream().map(account -> {
            AccountResponsed accountResponsed = new AccountResponsed();
            accountResponsed.setId(account.getId());
            accountResponsed.setUsername(account.getUsername());
            accountResponsed.setPassword(account.getPassword());
            accountResponsed.setEmail(account.getEmail());
            return accountResponsed;
        }).toList();
    }

    public AccountResponsed deleteAccount(Long id) {
        Account account=accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account Not Found"));
        AccountResponsed response = new AccountResponsed();
        response.setId(account.getId());
        response.setUsername(account.getUsername());
        response.setPassword(account.getPassword());
        response.setEmail(account.getEmail());
        accountRepository.delete(account);
        return response;
    }

}
