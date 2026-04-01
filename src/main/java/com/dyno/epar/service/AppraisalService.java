package com.dyno.epar.service;

import com.dyno.epar.dto.EmployeeBasicInfoDTO;
import com.dyno.epar.dto.InitiateAppraisalRequest;
import com.dyno.epar.entity.Appraisal;
import com.dyno.epar.entity.AppraisalCycle;
import com.dyno.epar.entity.AppraisalStatus;
import com.dyno.epar.entity.Employee;
import com.dyno.epar.repository.AppraisalCycleRepository;
import com.dyno.epar.repository.AppraisalRepository;
import com.dyno.epar.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AppraisalService {

    private final EmployeeRepository employeeRepository;
    private final AppraisalCycleRepository cycleRepository;
    private final AppraisalRepository appraisalRepository;

    public AppraisalService(EmployeeRepository employeeRepository, 
                            AppraisalCycleRepository cycleRepository, 
                            AppraisalRepository appraisalRepository) {
        this.employeeRepository = employeeRepository;
        this.cycleRepository = cycleRepository;
        this.appraisalRepository = appraisalRepository;
    }

    public EmployeeBasicInfoDTO getBasicInfo(String empCode) {
        Employee emp = employeeRepository.findByEmpCode(empCode)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        EmployeeBasicInfoDTO dto = new EmployeeBasicInfoDTO();
        dto.setEmployeeName(emp.getFullName());
        dto.setEmployeeCode(emp.getEmpCode());
        dto.setDateOfAppointment(emp.getDateOfAppointment());
        dto.setDateOfBirth(emp.getDateOfBirth());
        dto.setPresentPost(emp.getDesignation());
        
        if (emp.getDepartment() != null) {
            dto.setPresentLocation(emp.getDepartment().getLocation());
        }

        return dto;
    }

    @Transactional
    public String initiateAppraisal(InitiateAppraisalRequest request) {

        Employee employee = employeeRepository.findByEmpCode(request.getEmployeeCode()).orElseThrow(() -> new RuntimeException("Target Employee not found"));
        Employee forwarder = employeeRepository.findByEmpCode(request.getForwarderCode()).orElseThrow(() -> new RuntimeException("Forwarder not found"));
        Employee approver = employeeRepository.findByEmpCode(request.getApproverCode()).orElseThrow(() -> new RuntimeException("Approver not found"));
        Employee reviewer = employeeRepository.findByEmpCode(request.getReviewerCode()).orElseThrow(() -> new RuntimeException("Reviewer not found"));
//        Employee employee = employeeRepository.findById(request.getEmployeeId())
//                .orElseThrow(() -> new RuntimeException("Target Employee not found"));
        
        AppraisalCycle cycle = cycleRepository.findById(request.getCycleId())
                .orElseThrow(() -> new RuntimeException("Appraisal Cycle not found"));
        
//        Employee forwarder = employeeRepository.findById(request.getForwarderId())
//                .orElseThrow(() -> new RuntimeException("Forwarder not found"));
                
//        Employee approver = employeeRepository.findById(request.getApproverId())
//                .orElseThrow(() -> new RuntimeException("Approver not found"));
//
//        Employee reviewer = employeeRepository.findById(request.getReviewerId())
//                .orElseThrow(() -> new RuntimeException("Reviewer not found"));

        // Validation: Ensure the employee isn't assigned as their own authority
        if (employee.getEmpId().equals(forwarder.getEmpId()) || 
            employee.getEmpId().equals(approver.getEmpId()) || 
            employee.getEmpId().equals(reviewer.getEmpId())) {
            throw new IllegalArgumentException("Employee cannot be their own evaluating authority.");
        }

        Appraisal appraisal = new Appraisal();
        appraisal.setEmployee(employee);
        appraisal.setCycle(cycle);
        appraisal.setForwarder(forwarder);
        appraisal.setApprover(approver);
        appraisal.setReviewer(reviewer);
        appraisal.setStatus(AppraisalStatus.INITIATED);

        appraisalRepository.save(appraisal);
        
        return "Appraisal successfully initiated for " + employee.getFullName();
    }
}