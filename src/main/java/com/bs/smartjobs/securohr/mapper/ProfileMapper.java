package com.bs.smartjobs.securohr.mapper;

import com.bs.smartjobs.securohr.dto.ProfileReq;
import com.bs.smartjobs.securohr.model.Profile;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(
        componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface ProfileMapper {
  //  ProfileMapper INSTANCE = Mappers.getMapper(ProfileMapper.class);

   @Mappings({
            @Mapping(target = "profileId", ignore = true),
            @Mapping(target = "profileCd", ignore = true),
            @Mapping(target = "profileUserId", ignore = true),
            @Mapping(target = "profileAgentId", ignore = true),
            @Mapping(target = "profileModOn", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "profileDelFlag", constant = "N"),
            @Mapping(target = "profileCreateDate", expression = "java(java.time.LocalDateTime.now())")
    })
    Profile profileReqToProfile(ProfileReq req);

    void updateProfileFromReq(ProfileReq req, @MappingTarget Profile profile);
}
