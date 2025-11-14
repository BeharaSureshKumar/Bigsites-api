package com.bs.smartjobs.securohr.mapper;

import com.bs.smartjobs.securohr.dto.InterviewReq;
import com.bs.smartjobs.securohr.model.Interview;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;


@Mapper(componentModel = "spring")
public interface InterviewMapper {
    @Mappings({
            @Mapping(target = "interviewId", ignore = true)})

    Interview interviewReqToInterviewEntity(InterviewReq req);
}
