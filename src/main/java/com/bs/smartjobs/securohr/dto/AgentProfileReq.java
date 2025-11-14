package com.bs.smartjobs.securohr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AgentProfileReq {
    private String profileNm;
    private String profileDob;
    private String profileGender;
    private String profileMob;
    private String profileEmail;
    private String profileAddr;
    private String profileDist;
    private String profileState;
    private String profilePin;
    private String profileResume;
}
