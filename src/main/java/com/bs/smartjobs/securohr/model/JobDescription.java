package com.bs.smartjobs.securohr.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name="`employer_jd_tab`")
public class JobDescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employer_jd_id")
    private Long empJdId;

    @Column(name = "employer_id")
    private Long empId;

    @Column(name = "employer_jd_code", length = 10)
    private String empJdCd;

    @Column(name = "employer_jd_desc")
    private String empJdDesc;

    @Column(name = "employer_jd_remark")
    private String empJdRemark;

    @Column(name = "employer_jd_position_desg", length = 50)
    private String empJdDesignation;

    @Column(name = "employer_jd_position_location", length = 100)
    private String empJdLocation;

    @Column(name = "employer_jd_noof_positions")
    private Long empJdTotalPositions;

    @Column(name = "employer_jd_available_positions")
    private Long empJdAvailPositions;

    @Column(name = "employer_jd_submission_date")
    private LocalDate empJdSubOn;

    @Column(name = "employer_jd_approved_date")
    private LocalDate empJdApprOn;

    @Column(name = "employer_jd_datetime")
    private LocalDateTime empJdModOn;

    @Column(name = "employer_jd_delete_flag", length = 1)
    private String empJdelFlag;

    public static class Opportunity {

    }
}
