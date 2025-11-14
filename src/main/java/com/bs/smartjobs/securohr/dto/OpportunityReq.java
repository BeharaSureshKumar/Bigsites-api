package com.bs.smartjobs.securohr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OpportunityReq {
    private String oppurtunityCode;
    private String oppurtunityEmployerId;

    private String oppurtunityLocation;
    private String oppurtunityDesignation;
    private String oppurtunityJobDescription;
    private String oppurtunityEmail;
    private String oppurtunityPhone;
    private String oppurtunityIncharge;
    private String oppurtunityLastDate;
    private String oppurtunityCreateDate;
}
