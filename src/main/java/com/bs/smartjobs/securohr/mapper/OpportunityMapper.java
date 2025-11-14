package com.bs.smartjobs.securohr.mapper;

import com.bs.smartjobs.securohr.dto.OpportunityReq;
import com.bs.smartjobs.securohr.model.Opportunity;
import org.mapstruct.*;
import java.time.LocalDateTime;

@Mapper(
        componentModel = "spring",unmappedSourcePolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface OpportunityMapper {

    @Mappings({
      @Mapping(target = "oppurtunityId", ignore = true),
      @Mapping(target = "oppurtunityLastDate", expression = "java(parseStringToLocalDateTime(req.getOppurtunityLastDate()))"),
      @Mapping(target = "oppurtunityCreateDate", expression = "java(java.time.LocalDateTime.now())")
})
    Opportunity opportunityReqToOpportunity(OpportunityReq req);

    @Mappings({
            @Mapping(target = "oppurtunityId", ignore = true),
            @Mapping(target = "oppurtunityCreateDate", ignore = true),
            @Mapping(target = "oppurtunityLastDate", expression = "java(parseStringToLocalDateTime(req.getOppurtunityLastDate()))")
    })
    void updateOpportunityFromReq(OpportunityReq req, @MappingTarget Opportunity opportunity);

    default LocalDateTime parseStringToLocalDateTime(String dateString) {
        if (dateString == null || dateString.isEmpty()) {
            return null;
        }
        try {
            return LocalDateTime.parse(dateString);
        } catch (Exception e) {
            // If parsing fails, return null
            return null;
        }
    }
}
