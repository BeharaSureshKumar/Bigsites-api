package com.bs.smartjobs.securohr.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobSeekerReq {
    private String jsCd;
    private String jsNm;
    private String jsMob;
    private String jsAddr;
    private String jsDist;
    private String jsPin;
    private String jsState;
    private String jsCountry;
    private LocalDate jsDob;
    private String jsEmail;
    private String jsPass;
}
