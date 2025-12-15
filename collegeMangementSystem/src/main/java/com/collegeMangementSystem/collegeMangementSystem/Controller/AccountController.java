package com.collegeMangementSystem.collegeMangementSystem.Controller;

import com.collegeMangementSystem.collegeMangementSystem.DTO.Account.Dto.AccountRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.Account.Dto.AccountResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.BankDto.BankResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Account;
import com.collegeMangementSystem.collegeMangementSystem.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    @Autowired
    private AccountService accountService;
//
//    @PostMapping("/add/{id}")
//    public Account addAccount(@RequestBody Account account, @PathVariable int id) {
//        return accountService.addAccount(account, id);
//    }

    @PostMapping("/add")
    public ResponseEntity<AccountResponsed> addAccount(@RequestBody AccountRequest accountRequest) {
        Account account1 = accountService.createAccount(accountRequest);
        AccountResponsed accountResponsed = new AccountResponsed();
        accountResponsed.setId(account1.getId());
        accountResponsed.setUsername(account1.getUsername());
        accountResponsed.setPassword(account1.getPassword());
        accountResponsed.setEmail(account1.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(accountResponsed);
    }

//    @GetMapping("/all")
//    public ResponseEntity<List<Account>>AllAccounts(){
//     List<Account> allaccount=accountService.AllAccount();
//     return ResponseEntity.status(HttpStatus.OK).body(allaccount);
//    }

    @GetMapping("/allAccount")
    public ResponseEntity<List<AccountResponsed>> getAllAccount() {
        List<AccountResponsed> responses = accountService.getAllAccount();
        return ResponseEntity.ok(responses);
   }

    @DeleteMapping("/deleteAccount/{id}")
    public String deleteAccount(@PathVariable Long id){
   return accountService.deleteaccount(id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<AccountResponsed> deleteAccountById(@PathVariable Long id) {
        AccountResponsed deleted = accountService.deleteAccount(id);
        return ResponseEntity.ok(deleted);
    }


    @PutMapping("/updateAccount/{id}")
    public Account updateAccount(@PathVariable Long id, @RequestBody Account account){
        return accountService.updateAccount(id);
    }
   @GetMapping("getaccountbyId/{id}")
    public Account getAccountById(@PathVariable Long id){
        return accountService.getAccount(id);
   }

}
