package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.InterviewReq;
import com.bs.smartjobs.securohr.model.Interview;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface InterviewService {

    Flux<Interview> getInterviews();

    Mono<Interview> createInterview(InterviewReq req);

    Mono<Interview> findById(Long id);
}
