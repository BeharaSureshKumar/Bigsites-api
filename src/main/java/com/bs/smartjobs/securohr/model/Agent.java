package com.bs.smartjobs.securohr.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name="`agent_tab`")
public class Agent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "agent_id")
    private Long agentId;

    @Column(name = "agent_code", length = 15)
    private String agentCd;

    @Column(name = "agent_name", length = 40)
    private String agentNm;

    @Column(name = "agent_mobile", length = 13)
    private String agentMob;

    @Column(name = "agent_user_id")
    private Long agentUserId;

    @Column(name = "agent_address", length = 255)
    private String agentAddr;

    @Column(name = "agent_district", length = 45)
    private String agentDist;

    @Column(name = "agent_state", length = 45)
    private String agentState;

    @Column(name = "agent_pin", length = 15)
    private String agentPin;

    @Column(name = "agent_upi_id", length = 45)
    private String agentUpi;

    @Column(name = "agent_bank_name", length = 45)
    private String agentBankName;

    @Column(name = "agent_bank_acct", length = 45)
    private String agentBankAcct;

    @Column(name = "agent_ifsc_code", length = 45)
    private String agentIfscCode;

    @Column(name = "agent_create_date")
    private LocalDateTime agentCreateDate;

    @Column(name = "agent_approve_flag", length = 1)
    private String agentApproveFlag;

    @Column(name = "agent_mod_on")
    private LocalDateTime agentModOn;

    @Column(name = "agent_del_flag", length = 1)
    private String agentDelFlag;

}
