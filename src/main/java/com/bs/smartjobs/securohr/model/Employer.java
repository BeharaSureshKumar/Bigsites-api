package com.bs.smartjobs.securohr.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name="`employer_tab`")
public class Employer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employer_id")
    private Long empId;
    @Column(name = "employer_code", length = 6)
    private String empCd;
    @Column(name = "employer_name", length = 40)
    private String empNm;
    @Column(name = "employer_address", length = 40)
    private String empAddress;
    @Column(name = "employer_district", length = 40)
    private String empDistrict;
    @Column(name = "employer_state", length = 40)
    private String empState;
    @Column(name = "employer_pin", length = 40)
    private String empPin;
    @Column(name = "employer_email", length = 90)
    private String empEmail;
    @Column(name = "employer_phone", length = 15)
    private String empMob;
    @Column(name = "employer_incharge", length = 40)
    private String empIncharge;
    @Column(name = "employer_delete_flag", length = 1)
    private String empDeleteFlag;
    @Column(name = "employer_approval_flag", length = 1)
    private String empApprovalFlag;
    @Column(name = "employer_create_date", length = 40)
    private LocalDateTime empCreateDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employer_user_id", referencedColumnName = "user_id", nullable = false)
    private User empUser;

}
