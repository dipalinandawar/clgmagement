package com.collegeMangementSystem.collegeMangementSystem.Service;

import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeDeparmentResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Bank;
import com.collegeMangementSystem.collegeMangementSystem.Entity.College;
import com.collegeMangementSystem.collegeMangementSystem.Repository.CollegeRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class CollegeService {
    private final CollegeRepository collegeRepository;

    // Constructor Dependency Injection
    public CollegeService(CollegeRepository collegeRepository) {
        this.collegeRepository = collegeRepository;
    }

    // Create a new College record
    public College createCollege(CollegeRequest request) {

        // Convert CollegeRequest → College Entity
        College college = new College();
        college.setCollegeName(request.getCollegeName());
        college.setCity(request.getCity());
        // Save to database
        return collegeRepository.save(college);
    }

//    public List<College> AllCollege() {
//        return collegeRepository.findAll();
//    }

    public String deletecollege(Long id) {
        collegeRepository.deleteById(id);
        return "College deleted";
    }

    public College updateCollege(Long id) {
        College college1 = collegeRepository.findById(id).orElseThrow(() -> new RuntimeException("College not found"));
        college1.setCollegeName(college1.getCollegeName());
        college1.setCity(college1.getCity());
        return collegeRepository.save(college1);
    }

    public College getCollegeId(Long id) {
        return collegeRepository.findById(id).orElseThrow(() -> new RuntimeException("College not found"));
    }

    public List<CollegeResponsed> getAllColleges() {
        List<College> colleges = collegeRepository.findAll();

        return colleges.stream().map(college -> {
            CollegeResponsed collegeResponsed = new CollegeResponsed();
            collegeResponsed.setId(college.getId());
            collegeResponsed.setCollegeName(college.getCollegeName());
            collegeResponsed.setCity(college.getCity());
            return collegeResponsed;
        }).toList();
    }

    public CollegeDeparmentResponsed updateId(Long id, CollegeRequest collegeRequest) {
        College college=collegeRepository.findById(id).orElseThrow(() -> new RuntimeException("College not found"));
        college.setCollegeName(collegeRequest.getCollegeName());
        college.setCity(collegeRequest.getCity());

        College updateCollege=collegeRepository.save(college);

        CollegeDeparmentResponsed responses=new CollegeDeparmentResponsed();
        responses.setId(updateCollege.getId());
        responses.setCollegeName(updateCollege.getCollegeName());
        responses.setCity(updateCollege.getCity());

        if(updateCollege.getCollegeName()!=null){
        }
        return responses;
    }

    public CollegeResponsed deleteCollege(Long id) {
    College college=collegeRepository.findById(id).orElseThrow(()->new RuntimeException("College Not Found"));
    CollegeResponsed response=new CollegeResponsed();
    response.setId(college.getId());
    response.setCollegeName(college.getCollegeName());
    response.setCity(college.getCity());
    collegeRepository.delete(college);
    return response;
    }
}

