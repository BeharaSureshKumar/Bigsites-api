package com.bs.smartjobs.securohr.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name="`profile_tab`")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "profile_id")
    private Long profileId;

    @Column(name = "profile_code", length = 15)
    private String profileCd;

    @Column(name = "profile_name", length = 40)
    private String profileNm;

    @Column(name = "profile_mobile", length = 13)
    private String profileMob;

    @Column(name = "profile_dob", length = 10)
    private String profileDob;

    @Column(name = "profile_gender", length = 1)
    private String profileGender;

    @Column(name = "profile_education", length = 45)
    private String profileEdu;

    @Column(name = "profile_experience", length = 45)
    private String profileExp;

    @Column(name = "profile_agent_id")
    private Long profileAgentId;

    @Column(name = "profile_user_id")
    private Long profileUserId;

    @Column(name = "profile_email", length = 255)
    private String profileEmail;

    @Column(name = "profile_resume")
    private String profileResume;

    @Column(name = "profile_address", length = 255)
    private String profileAddr;

    @Column(name = "profile_district", length = 45)
    private String profileDist;

    @Column(name = "profile_state", length = 45)
    private String profileState;

    @Column(name = "profile_pin", length = 15)
    private String profilePin;

    @Column(name = "profile_apprv_flag", length = 1)
    private String profileApproveFlag;

    @Column(name = "profile_comm_flag", length = 1)
    private String profileCommissionFlag;

    @Column(name = "profile_create_date")
    private LocalDateTime profileCreateDate;

    @Column(name = "profile_mod_on")
    private LocalDateTime profileModOn;

    @Column(name = "profile_del_flag", length = 1)
    private String profileDelFlag;
}
