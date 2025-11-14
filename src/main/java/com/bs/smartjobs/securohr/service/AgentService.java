package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.AgentProfileReq;
import com.bs.smartjobs.securohr.dto.AgentReq;
import com.bs.smartjobs.securohr.dto.ProfileReq;
import com.bs.smartjobs.securohr.model.Agent;
import com.bs.smartjobs.securohr.model.Profile;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface AgentService {
    Flux<Agent> getAgents();
    Mono<Agent> getById(Long id);
    Mono<Agent> getByUserId(Long userId);
    Mono<Agent> createAgent(AgentReq req);
    Mono<Agent> updateAgent(Long id, AgentReq req);
    Mono<Agent> deleteAgent(Long id, String deleteFlag);
    Flux<Profile> getProfiles(Long agentId);
    Flux<Profile> getAUProfiles(Long agentId, String auflag);
    Flux<Profile> getProfilesCommissionDue(Long agentId);
    List<String> getProfileCounts(Long agentId);
    Mono<Profile> createAgentProfile(Long id, AgentProfileReq req);
}
