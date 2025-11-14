package com.bs.smartjobs.securohr.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name="`oppurtunity_tab`")
public class Opportunity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="oppurtunity_id")
    private Long oppurtunityId;

    @Column(name = "oppurtunity_code", length = 15)
    private String oppurtunityCode;

    @NotBlank(message = "oppurtunityEmployerId is required")
    @Column(name = "oppurtunity_employer_id", length = 15)
    private String oppurtunityEmployerId;

    @Column(name = "oppurtunity_location", length = 13)
    private String oppurtunityLocation;

    @Column(name = "oppurtunity_designation", length = 10)
    private String oppurtunityDesignation;

    @Column(name = "oppurtunity_job_description", length = 45)
    private String oppurtunityJobDescription;

    @Column(name = "oppurtunity_email", length = 90)
    private String oppurtunityEmail;

    @Column(name = "oppurtunity_phone", length = 15)
    private String oppurtunityPhone;

    @Column(name = "oppurtunity_incharge", length = 40)
    private String oppurtunityIncharge;

    @Column(name = "oppurtunity_last_date")
    private LocalDateTime oppurtunityLastDate;

    @Column(name = "oppurtunity_create_date")
    private LocalDateTime oppurtunityCreateDate;
}
