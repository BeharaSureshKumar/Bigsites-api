package com.bs.smartjobs.securohr.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name="`job_seeker_tab`")
public class JobSeeker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_seeker_id")
    private Long jsId;

    @Column(name = "job_seeker_code", length = 9)
    private String jsCd;

    @Column(name = "job_seeker_name", length = 45)
    private String jsNm;

    @Column(name = "job_seeker_user_id")
    private Long jsUserId;

    @Column(name = "job_seeker_mobile", length = 13)
    private String jsMob;

    @Column(name = "job_seeker_addr", length = 200)
    private String jsAddr;

    @Column(name = "job_seeker_district", length = 45)
    private String jsDist;

    @Column(name = "job_seeker_pin", length = 6)
    private String jsPin;

    @Column(name = "job_seeker_state", length = 45)
    private String jsState;

    @Column(name = "job_seeker_country", length = 45)
    private String jsCountry;

    @Column(name = "job_seeker_datetime")
    private LocalDateTime jsModOn;

    @Column(name = "job_seeker_delete_flag", length = 1)
    private String jsDelFlag;

    @Column(name = "job_seeker_dob")
    private LocalDate jsDob;
}
