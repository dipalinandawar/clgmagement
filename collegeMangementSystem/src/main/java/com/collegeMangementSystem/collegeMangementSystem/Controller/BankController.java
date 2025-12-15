package com.collegeMangementSystem.collegeMangementSystem.Controller;

import com.collegeMangementSystem.collegeMangementSystem.DTO.BankDto.BankAccountResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.BankDto.BankRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.BankDto.BankResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Bank;
import com.collegeMangementSystem.collegeMangementSystem.Entity.College;
import com.collegeMangementSystem.collegeMangementSystem.Service.BankService;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bank")
public class BankController {

    private final BankService bankService;
    public BankController(BankService bankService) {
        this.bankService = bankService;
    }
//   @PostMapping("/add")
//   public ResponseEntity<Bank>createBank(@RequestBody BankRequest bankRequest){
//   Bank bank= BankService.createBank(bankRequest);
//  return ResponseEntity.status(HttpStatus.CREATED).body(bank);
//    }

    @PostMapping("/addBank")
    public ResponseEntity<BankResponsed> createBank(@RequestBody BankRequest bankRequest) {
        Bank bank = bankService.createBank(bankRequest);
        BankResponsed bankResponsed = new BankResponsed();
        bankResponsed.setBankName(bank.getBankName());
        bankResponsed.setBankCode(bank.getBankCode());
        bankResponsed.setBankAccount(bank.getBankAccount());
        return ResponseEntity.status(HttpStatus.CREATED).body(bankResponsed);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Bank>> AllBank(){
        List<Bank> allbank=bankService.AllBank();
        return ResponseEntity.status(HttpStatus.OK).body(allbank);
    }

    @GetMapping("/allBank")
    public ResponseEntity<List<BankResponsed>> AllBankResponsed(){
        List<BankResponsed>responses=bankService.getAllBank();
        return ResponseEntity.ok(responses);
    }

//    @DeleteMapping("/deleteBank/{id}")
//    public String deleteBank(@PathVariable Long id) {
//        return bankService.deleteBank(id);
//    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<BankResponsed>deleteBank(@PathVariable Long id){
        BankResponsed deleted=bankService.deleteBank(id);
        return ResponseEntity.ok(deleted);
    }

//    @PutMapping("/updateBank/{id}")
//    public Bank updateBank(@PathVariable Long id,@RequestBody Bank bank){
//        return bankService.updateBank(id,bank);
//    }
   @PutMapping("/update/{id}")
   public ResponseEntity<BankAccountResponsed> updateBank(@PathVariable Long id,@RequestBody BankRequest bankRequest){
        BankAccountResponsed updateBank=bankService.upadteId(id, bankRequest);
        return ResponseEntity.ok(updateBank);
   }

    @GetMapping("/getbankbyid/{id}")
    public Bank getBankById(@PathVariable Long id){
        return bankService.getBankId(id);
  }

}
