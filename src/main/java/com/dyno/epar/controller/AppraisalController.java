package com.dyno.epar.controller;

import com.dyno.epar.dto.EmployeeBasicInfoDTO;
import com.dyno.epar.dto.InitiateAppraisalRequest;
import com.dyno.epar.service.AppraisalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/appraisals")
@CrossOrigin(origins = "*") // Update this to your frontend URL in production
public class AppraisalController {

    private final AppraisalService appraisalService;

    public AppraisalController(AppraisalService appraisalService) {
        this.appraisalService = appraisalService;
    }

    @GetMapping("/basic-info/{empCode}")
    public ResponseEntity<EmployeeBasicInfoDTO> fetchBasicInfo(@PathVariable String empCode) {
        return ResponseEntity.ok(appraisalService.getBasicInfo(empCode));
    }

    @PostMapping("/initiate")
    public ResponseEntity<String> initiateSectionOne(@RequestBody InitiateAppraisalRequest request) {
        String responseMessage = appraisalService.initiateAppraisal(request);
        return ResponseEntity.ok(responseMessage);
    }
}