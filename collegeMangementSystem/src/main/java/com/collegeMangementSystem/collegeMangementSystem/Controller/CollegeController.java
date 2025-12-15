package com.collegeMangementSystem.collegeMangementSystem.Controller;

import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeDeparmentResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Bank;
import com.collegeMangementSystem.collegeMangementSystem.Entity.College;
import com.collegeMangementSystem.collegeMangementSystem.Service.CollegeService;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/college")
public class CollegeController {

    private final CollegeService collegeService;

    // Constructor Injection (Recommended)
    public CollegeController(CollegeService collegeService) {
        this.collegeService = collegeService;
    }

    @PostMapping("/addCollege")
    public ResponseEntity<CollegeResponsed> createCollege(@RequestBody CollegeRequest collegeRequest) {
        College college = collegeService.createCollege(collegeRequest);

        CollegeResponsed collegeResponsed = new CollegeResponsed();
        collegeResponsed.setId(college.getId());
        collegeResponsed.setCollegeName(college.getCollegeName());
        collegeResponsed.setCity(college.getCity());

        return ResponseEntity.status(HttpStatus.CREATED).body(collegeResponsed);
    }

//    @GetMapping("/getall")
//    public ResponseEntity<CollegeResponsed> getAllCollege() {
//        List<CollegeResponsed> responses = collegeService.getAllColleges();
//        return ResponseEntity.ok(responses);
//    }

       @PutMapping("/updateCollege/{id}")
       public College updateCollege(@PathVariable Long id, @RequestBody CollegeRequest collegeRequest) {
           return collegeService.updateCollege(id);
       }

//    @PutMapping("/update/{id}")
//    public ResponseEntity<CollegeDeparmentResponsed> updateCollege(@PathVariable Long id,@RequestBody CollegeRequest collegeRequest) {
//        CollegeDeparmentResponsed updateCollege = collegeService.updateId(id, collegeRequest);
//        return ResponseEntity.ok(updateCollege);
//    }

    @GetMapping("/getcollegebyid/{id}")
    public College getCollegeById(@PathVariable Long id) {
        return collegeService.getCollegeId(id);
    }

   @DeleteMapping("/delete/{id}")
   public ResponseEntity<CollegeResponsed> deleteCollege(@PathVariable Long id) {
        CollegeResponsed deleted = collegeService.deleteCollege(id);
        return ResponseEntity.ok(deleted);
    }

//    @DeleteMapping("/deleteCollege/{id}")
//    public String deleteCollege(@PathVariable Long id){
//        return collegeService.deletecollege(id);
//    }
// i am depali

}



