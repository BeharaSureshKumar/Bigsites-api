package com.bs.smartjobs.securohr.mapper;

import com.bs.smartjobs.securohr.dto.OpportunitySelectionReq;
import com.bs.smartjobs.securohr.model.Opportunity;
import com.bs.smartjobs.securohr.model.Profile;
import com.bs.smartjobs.securohr.model.OpportunitySelection;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface OpportunitySelectionMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "oppurtunityId", source = "oppurtunityId", qualifiedByName = "toOpportunity")
    @Mapping(target = "profileId", source = "profileId", qualifiedByName = "toProfile")
    @Mapping(target = "opportunitySelectionCreateDate", expression = "java(java.time.LocalDate.now())")
    OpportunitySelection toEntity(OpportunitySelectionReq dto);

    @Named("toOpportunity")
    default Opportunity toOpportunity(Long id) {
        if (id == null) return null;
        Opportunity opportunity = new Opportunity();
        opportunity.setOppurtunityId(id);
        return opportunity;
    }

    @Named("toProfile")
    default Profile toProfile(Long id) {
        if (id == null) return null;
        Profile profile = new Profile();
        profile.setProfileId(id);
        return profile;
    }

    OpportunitySelection toDto(OpportunitySelection entity);
}