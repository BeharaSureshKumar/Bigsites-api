package com.bs.smartjobs.securohr.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name="`interview_tab`")
public class Interview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="interview_id")
    private Long interviewId;

    @Column(name = "interview_oppurtunity_select_id", length = 5)
    private String interviewOppurtunitySelectId;

    @Column(name = "interview_date", length = 15)
    private LocalDate interviewDate;

    @Column(name = "interview_time", length = 15)
    private LocalDateTime interviewTime;

    @Column(name = "interview_venue", length = 50)
    private String interviewVenue;

    @Column(name = "interview_instruction", length = 255)
    private String interviewInstruction;

    @Column(name = "interview_last_date", length = 15)
    private LocalDate interviewLastDate;

    @Column(name = "interview_confirm_date", length = 15)
    private LocalDate interviewConfirmDate;

    @Column(name = "interview_create_date", length = 15)
    private LocalDate interviewCreateDate;

}
