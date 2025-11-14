package com.bs.smartjobs.securohr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InterviewReq {
    private String interviewOppurtunitySelectId;
    private LocalDate interviewDate;
    private LocalDateTime interviewTime;
    private String interviewVenue;
    private String interviewInstruction;
    private LocalDate interviewLastDate;
    private LocalDate interviewConfirmDate;
    private LocalDate interviewCreateDate;
}
