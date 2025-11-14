package com.bs.smartjobs.securohr.dto;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployerReq {
    private Long empUserId;
    private String empCd;
    private String empNm;
    private String empAddress;
    private String empDistrict;
    private String empState;
    private String empPin;
    private String empEmail;
    private String empMob;
    private String empIncharge;
    private String empDeleteFlag;
    private String empApprovalFlag;
    private String empCreateDate;
}
