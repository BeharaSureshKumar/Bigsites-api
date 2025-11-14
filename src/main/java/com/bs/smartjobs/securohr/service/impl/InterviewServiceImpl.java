package com.bs.smartjobs.securohr.service.impl;

import com.bs.smartjobs.securohr.dto.InterviewReq;
import com.bs.smartjobs.securohr.mapper.InterviewMapper;
import com.bs.smartjobs.securohr.model.Interview;
import com.bs.smartjobs.securohr.model.Profile;
import com.bs.smartjobs.securohr.repository.InterviewRepository;
import com.bs.smartjobs.securohr.service.InterviewService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
@Service
@Slf4j
public class InterviewServiceImpl implements InterviewService {

    private final InterviewRepository repository;
    private final InterviewMapper interviewMapper;
    @Autowired
    public InterviewServiceImpl(InterviewRepository repository, InterviewMapper interviewMapper) {
        this.repository = repository;
        this.interviewMapper = interviewMapper;
    }

    @Override
    public Flux<Interview> getInterviews() {
        return null;
    }

    @Override
    public Mono<Interview> createInterview(InterviewReq req) {
        log.info("InterviewServiceImpl:: createInterview");
        Interview interview = interviewMapper.interviewReqToInterviewEntity(req);
        return Mono.justOrEmpty(repository.save(interview));
    }

    @Override
    public Mono<Interview> findById(Long id) {
        return null;
    }
}
