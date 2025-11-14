package com.bs.smartjobs.securohr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileReq {
    private Long profileId;
    private String profileEmail;
    private String profilePass;
    private String profileCd;
    private String profileNm;
    private String profileMob;
    private String profileAddr;
    private String profileDist;
    private String profileState;
    private String profilePin;
    private String profileDob;
    private String profileGender;
    private String profileEdu;
    private String profileExp;
    private String profileResume;
    private String profileApproveFlag;
    private long profileUserId;
    private String profileAgentId;
}
