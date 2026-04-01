package com.dyno.epar.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EmployeeBasicInfoDTO {
    private String employeeName;
    private String employeeCode; // Maps to Employee ID in UI
    private LocalDate dateOfAppointment; // UI shows "Year", but sending full date is safer
    private LocalDate dateOfBirth;
    private String presentPost; // From designation
    private String presentLocation; // From department location
}