package com.bs.smartjobs.securohr.dto;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserReq {
    private String userEmail;
    private String userPass;
    private String userType;
}
