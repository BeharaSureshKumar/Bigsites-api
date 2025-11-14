package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.JobSeekerReq;
import com.bs.smartjobs.securohr.dto.ProfileReq;
import com.bs.smartjobs.securohr.model.JobSeeker;
import com.bs.smartjobs.securohr.model.Profile;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface JobSeekerService {
    Flux<Profile> getJobSeekers();
    Flux<Profile> findAllActiveJobSeeker();
    Flux<Profile> findAllInactiveJobSeeker();
    Mono<Profile> findById(Long id);
    Mono<Profile> createJobSeeker(ProfileReq req);
    Mono<Profile> updateJobSeeker(Long id, ProfileReq req);
    Mono<Profile> deleteJobSeeker(Long id, String deleteFlag);
    Mono<Profile> getByUserId(Long userId);

}
