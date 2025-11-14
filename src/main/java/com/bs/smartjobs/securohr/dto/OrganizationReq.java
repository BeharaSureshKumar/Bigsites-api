package com.bs.smartjobs.securohr.dto;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationReq {
    private String orgCd;
    private String orgNm;
    private String orgAddr;
    private String orgDist;
    private String orgPin;
    private String orgState;
    private String orgEmail;
    private String orgPass;
}
