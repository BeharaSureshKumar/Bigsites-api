package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.JobDescriptionReq;
import com.bs.smartjobs.securohr.model.JobDescription;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface JobDescriptionService {
    Flux<JobDescription> getJobDescriptions();
    Flux<JobDescription> findAllActiveJobDescriptions();
    Flux<JobDescription> findAllInactiveJobDescriptions();
    Flux<JobDescription> findAllActiveJobDescriptionsByEmpId(Long empId);
    Mono<JobDescription> findById(Long id);
    Mono<JobDescription> createJobDescription(JobDescriptionReq req);
    Mono<JobDescription> updateJobDescription(Long id, JobDescriptionReq req);
    Mono<JobDescription> deleteJobDescription(Long id, String deleteFlag);
}
