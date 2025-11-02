package com.JobFindingPlatform.Controller;

import com.JobFindingPlatform.DTO.ApplicationDTO;
import com.JobFindingPlatform.Enum.ApplicationStatus;
import com.JobFindingPlatform.Enum.JobType;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apllications")
@RequiredArgsConstructor
public class ApplicationController {


    @Autowired
    private com.JobFindingPlatform.ApplicationService.ApplicationService appService;


    @PostMapping("/apply")
    public ResponseEntity<String> apply(@RequestBody ApplicationDTO dto ){
        appService.apply(dto);
        return ResponseEntity.ok("Application got Submitted");
    }

    @GetMapping("/jobSeeker")
    public ResponseEntity<List<ApplicationDTO>> getJobSeekerApplication(@RequestParam String jobSeekerEmail){
        return ResponseEntity.ok(appService.getByJobSeekerEmail(jobSeekerEmail));
    }

    @GetMapping("/recruiter")
    public ResponseEntity<List<ApplicationDTO>>getRecruiterApplication(@RequestParam String recruiterEmail ){
        return ResponseEntity.ok(appService.getByRecruiterEmail(recruiterEmail));
    }
    @GetMapping("/jobType")
    public ResponseEntity<List<ApplicationDTO>>getByJobType(@RequestParam JobType jobType){
        return ResponseEntity.ok(appService.getByJobType(jobType));
    }
    @GetMapping("/search/{jobTitle}")
    public ResponseEntity<List<ApplicationDTO>>getByJobTitle(@PathVariable String jobTitle){
        return ResponseEntity.ok(appService.getByJobTitle(jobTitle));

    }

    @PostMapping("/update-status")
    public ResponseEntity<String> updateStatus(@RequestParam Long id,@RequestParam ApplicationStatus status){
        appService.updateStatus(id, status);
        return ResponseEntity.ok("Status got updated");
    }
}



