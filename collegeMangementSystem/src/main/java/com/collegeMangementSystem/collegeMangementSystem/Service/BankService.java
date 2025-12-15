package com.collegeMangementSystem.collegeMangementSystem.Service;

import com.collegeMangementSystem.collegeMangementSystem.DTO.Account.Dto.AccountResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.BankDto.BankAccountResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.BankDto.BankRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.BankDto.BankResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeDeparmentResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Account;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Bank;
import com.collegeMangementSystem.collegeMangementSystem.Entity.College;
import com.collegeMangementSystem.collegeMangementSystem.Repository.AccountRepository;
import com.collegeMangementSystem.collegeMangementSystem.Repository.BankRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class BankService {
    private final BankRepository bankRepository;
    private final AccountRepository accountRepository;

    public BankService(BankRepository bankRepository, AccountRepository accountRepository) {
        this.bankRepository = bankRepository;
        this.accountRepository = accountRepository;
    }
//
//    public static Bank createBank(BankRequest bankRequest) {
//        Bank bank = new Bank();
//        bank.setBankName(bankRequest.getBankName());
//        bank.setBankAccount(bankRequest.getBankAccount());
//        bank.setBankCode(bankRequest.getBankCode());
//        return bank;
//    }
    public Bank createBank (BankRequest request) {
        com.collegeMangementSystem.collegeMangementSystem.Entity.Bank bank = new Bank();
        bank.setBankAccount(request.getBankName());
        bank.setBankCode(request.getBankCode());
        bank.setBankAccount(request.getBankAccount());
        return bankRepository.save(bank);
    }

//    public String deleteBank(Long id) {
//        bankRepository.deleteById(id);
//        return "bank deleted successfully";
//    }

    public BankResponsed deleteBank(Long id){
        Bank  bank=bankRepository.findById(id).orElseThrow(()->new RuntimeException("bank not found"));
        BankResponsed response=new BankResponsed();
        response.setId(bank.getId());
        response.setBankName(bank.getBankName());
        response.setBankCode(bank.getBankCode());
        response.setBankAccount(bank.getBankAccount());
        bankRepository.delete(bank);
        return response;
    }

    public Bank updateBank(Long id, Bank bank){
        Bank bank1 = bankRepository.findById(id).orElseThrow(() -> new RuntimeException("Bank id is not present"));
        //     Bank bank1=bankRepository.findById(id).get();
        bank1.setId(bank.getId());
        bank1.setBankName(bank.getBankName());
        bank1.setBankCode(bank.getBankCode());
        bank1.setBankAccount(bank.getBankAccount());
        return bankRepository.save(bank1);
    }

    public Bank getBankId(Long id) {
        return bankRepository.findById(id).orElseThrow(() -> new RuntimeException("Bank id is not present"));
    }

    public BankAccountResponsed upadteId(Long id, BankRequest bankRequest) {
        Bank bank=bankRepository.findById(id).orElseThrow(()->new RuntimeException("Bank id is not present"));
        bank.setId(bank.getId());
        bank.setBankName(bank.getBankName());
        bank.setBankCode(bank.getBankCode());
        bank.setBankAccount(bank.getBankAccount());

        Bank upadteBank=bankRepository.save(bank);
        BankAccountResponsed bankAccountResponsed=new BankAccountResponsed();
        bankAccountResponsed.setId(bank.getId());
        bankAccountResponsed.setBankName(bank.getBankName());
        bankAccountResponsed.setBankCode(bank.getBankCode());
        bankAccountResponsed.setBankAccount(bank.getBankAccount());

        if (upadteBank.getBankName()!=null) {
        }
        return bankAccountResponsed;

    }

    public List<Bank> AllBank() {
        return  bankRepository.findAll();
    }

    public List<BankResponsed> getAllBank() {
        List<Account> accounts=accountRepository.findAll();

        return accounts.stream().map( account-> {
            BankResponsed bankResponsed = new BankResponsed();
            bankResponsed.setId(bankResponsed.getId());
            bankResponsed.setBankName(bankResponsed.getBankName());
            bankResponsed.setBankCode(bankResponsed.getBankCode());
            bankResponsed.setBankAccount(bankResponsed.getBankAccount());
            return bankResponsed;

        }).toList();

    }

    }


