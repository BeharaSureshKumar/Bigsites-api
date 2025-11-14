package com.bs.smartjobs.securohr.controller;

import com.bs.smartjobs.securohr.dto.AgentProfileReq;
import com.bs.smartjobs.securohr.dto.AgentReq;
import com.bs.smartjobs.securohr.model.Agent;
import com.bs.smartjobs.securohr.model.Profile;
import com.bs.smartjobs.securohr.service.AgentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

import static com.bs.smartjobs.securohr.util.AppConstants.NO_FLAG;
import static com.bs.smartjobs.securohr.util.AppConstants.YES_FLAG;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/agents")
@Slf4j
public class AgentController {
    @Autowired
    private AgentService service;

    @GetMapping("")
    public Flux<Agent> getAgents () {
        log.info("AgentController: getAgents");
        return service.getAgents();
    }

    @GetMapping("/{userId}")
    public Mono<Agent> getByUserId(@PathVariable Long userId) {
        log.info("AgentController: getByUserId({})", userId);
        return service.getByUserId(userId);
    }

    @PostMapping("")
    public Mono<Agent> createAgent(@RequestBody AgentReq req) {
        log.info("AgentController: createAgent");
        return service.createAgent(req);
    }

    @PatchMapping("/{id}")
    public Mono<Agent> updateAgent(
            @PathVariable Long id,
            @RequestBody AgentReq req) {
        log.info("AgentController: updateAgent");
        return service.updateAgent(id, req);
    }

    @DeleteMapping("/{id}")
    public Mono<Agent> deleteAgent(
            @PathVariable Long id,
            @RequestHeader String delFlag) {
        log.info("AgentController: deleteAgent");
        return service.deleteAgent(id, delFlag);
    }

    @GetMapping("/profileCounts/{id}")
    public List<String> getProfileCounts(@PathVariable Long id) {
        log.info("AgentController: getProfileCounts({})", id);
        return service.getProfileCounts(id);
    }

    @GetMapping("/profiles/{id}")
    public Flux<Profile> getProfiles(@PathVariable Long id) {
        log.info("AgentController: getProfiles({})", id);
        return service.getProfiles(id);
    }

    @GetMapping("/profilesCommissionDue/{id}")
    public Flux<Profile> getProfilesCommissionDue(@PathVariable Long id) {
        log.info("AgentController: getProfilesCommissionDue({})", id);
        return service.getProfilesCommissionDue(id);
    }

    @GetMapping("/profilesApprove/{id}")
    public Flux<Profile> getApprovedProfiles(@PathVariable Long id) {
        log.info("AgentController: getApprovedProfiles({})", id);
        return service.getAUProfiles(id, YES_FLAG);
    }

    @GetMapping("/profilesUnapprove/{id}")
    public Flux<Profile> getUnapprovedProfiles(@PathVariable Long id) {
        log.info("AgentController: getUnapprovedProfiles({})", id);
        return service.getAUProfiles(id, NO_FLAG);
    }

    @PostMapping("/profiles/{id}")
    public Mono<Profile> createAgentProfile(
            @PathVariable Long id,
            @RequestBody AgentProfileReq req) {
        log.info("AgentController: createAgentProfile({})", id);
        return service.createAgentProfile(id, req);
    }
}
