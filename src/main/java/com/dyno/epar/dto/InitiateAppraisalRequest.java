package com.dyno.epar.dto;

import lombok.Data;

@Data
public class InitiateAppraisalRequest {
    private String employeeCode;
    private Integer cycleId; // Links to Q1 2026, Q2 2026, etc.
    private String forwarderCode;
    private String approverCode;
    private String reviewerCode;
}