package com.bs.smartjobs.securohr.dto;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AgentReq {
    private String agentEmail;
    private String agentPass;
    private String agentCd;
    private String agentNm;
    private String agentMob;
    private String agentAddr;
    private String agentDist;
    private String agentState;
    private String agentPin;
    private String agentUpi;
    private String agentBankName;
    private String agentBankAcct;
    private String agentIfscCode;
}
