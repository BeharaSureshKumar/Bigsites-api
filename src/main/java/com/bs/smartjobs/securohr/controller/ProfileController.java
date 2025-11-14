package com.bs.smartjobs.securohr.controller;

import com.bs.smartjobs.securohr.dto.AgentProfileReq;
import com.bs.smartjobs.securohr.dto.ProfileReq;
import com.bs.smartjobs.securohr.model.Profile;
import com.bs.smartjobs.securohr.service.ProfileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/profiles")
@Slf4j
public class ProfileController {
    @Autowired
    private ProfileService service;

    @GetMapping("")
    public Flux<Profile> getProfiles () {
        log.info("ProfileController: getProfiles");
        return service.getProfiles();
    }

    @GetMapping("/{userId}")
    public Mono<Profile> getByUserId(@PathVariable Long userId) {
        log.info("ProfileController: getByUserId({})", userId);
        return service.getByUserId(userId);
    }

    @PostMapping("")
    public Mono<Profile> createProfile(@RequestBody ProfileReq req) {
        log.info("ProfileController: createProfile");
        return service.createProfile(req);
    }

    @PatchMapping("/{id}")
    public Mono<Profile> updateProfile(
            @PathVariable Long id,
            @RequestBody ProfileReq req) {
        log.info("ProfileController: updateProfile");
        return service.updateProfile(id, req);
    }

    @DeleteMapping("/{id}")
    public Mono<Profile> deleteProfile(
            @PathVariable Long id,
            @RequestHeader String delFlag) {
        log.info("ProfileController: deleteProfile");
        return service.deleteProfile(id, delFlag);
    }

    @PatchMapping("/agent/{id}")
    public Mono<Profile> updateAgentProfile(
            @PathVariable Long id,
            @RequestBody AgentProfileReq req) {
        log.info("ProfileController: updateAgentProfile({})", id);
        return service.updateAgentProfile(id, req);
    }
}
