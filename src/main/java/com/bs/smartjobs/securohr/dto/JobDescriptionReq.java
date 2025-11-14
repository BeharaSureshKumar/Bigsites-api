package com.bs.smartjobs.securohr.dto;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobDescriptionReq {
    private Long empId;
    private String empJdCd;
    private String empJdDesc;
    private String empJdRemark;
    private String empJdDesignation;
    private String empJdLocation;
    private Long empJdTotalPositions;
    private Long empJdAvailPositions;
    private String empJdSubOn;
    private String empJdApprOn;
}
