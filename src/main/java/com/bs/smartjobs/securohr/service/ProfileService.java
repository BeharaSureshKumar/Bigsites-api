package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.AgentProfileReq;
import com.bs.smartjobs.securohr.dto.ProfileReq;
import com.bs.smartjobs.securohr.model.Profile;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProfileService {
    Flux<Profile> getProfiles();
    Mono<Profile> getById(Long id);
    Mono<Profile> getByUserId(Long userId);
    Mono<Profile> createProfile(ProfileReq req);
    Mono<Profile> updateProfile(Long id, ProfileReq req);
    Mono<Profile> deleteProfile(Long id, String deleteFlag);
    Mono<Profile> updateAgentProfile(Long id, AgentProfileReq req);
}
