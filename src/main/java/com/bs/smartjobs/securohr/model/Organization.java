package com.bs.smartjobs.securohr.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="`organization_tab`")
public class Organization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "organization_id")
    private Long orgId;

    @Column(name = "organization_code", length = 9)
    private String orgCd;

    @Column(name = "organization_name", length = 100)
    private String orgNm;

    @Column(name = "organization_address", length = 200)
    private String orgAddr;

    @Column(name = "organization_district", length = 45)
    private String orgDist;

    @Column(name = "organization_pin", length = 6)
    private String orgPin;

    @Column(name = "organization_state", length = 45)
    private String orgState;

    @Column(name = "organization_user_id")
    private Long orgUserId;

    @Column(name = "organization_datetime")
    private LocalDateTime orgModOn;

    @Column(name = "organization_delete_flag", length = 1)
    private String orgDelFlag;
}
