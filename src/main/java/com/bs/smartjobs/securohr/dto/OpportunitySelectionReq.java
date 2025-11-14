package com.bs.smartjobs.securohr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OpportunitySelectionReq {
    private Long oppurtunityId;
    private Long profileId;
}
