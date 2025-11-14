package com.bs.smartjobs.securohr.controller;

import com.bs.smartjobs.securohr.dto.JobSeekerReq;
import com.bs.smartjobs.securohr.dto.ProfileReq;
import com.bs.smartjobs.securohr.model.Profile;
import com.bs.smartjobs.securohr.service.JobSeekerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/jobseekers")
@Slf4j
public class JobSeekerController {
    @Autowired
    private JobSeekerService service;

    @GetMapping("")
    public Flux<Profile> getJobSeekers () {
        log.info("JobSeekerController: getJobSeekers");
        return service.getJobSeekers();
    }

    @GetMapping("active")
    public Flux<Profile> findAllActiveJobSeeker() {
        log.info("JobSeekerController: findAllActiveJobSeeker");
        return service.findAllActiveJobSeeker();
    }

    @GetMapping("inactive")
    public Flux<Profile> findAllInactiveJobSeeker() {
        log.info("JobSeekerController: findAllInactiveJobSeeker");
        return service.findAllInactiveJobSeeker();
    }

    @GetMapping("/{id}")
    public Mono<Profile> findById(@PathVariable Long id) {
        log.info("JobSeekerController: findById({})", id);
        return service.findById(id);
    }

    @PostMapping("")
    public Mono<Profile> createJobSeeker(@RequestBody ProfileReq req) {
        log.info("JobSeekerController: createJobSeeker");
        return service.createJobSeeker(req);
    }

    @GetMapping("user/{userId}")
    public Mono<Profile> getByUserId(@PathVariable Long userId) {
        log.info("JobSeekerController: getByUserId({})", userId);
        return service.getByUserId(userId);
    }

    @PatchMapping("/{id}")
    public Mono<Profile> updateJobSeeker(
            @PathVariable Long id,
            @RequestBody ProfileReq req) {
        log.info("JobSeekerController: updateJobSeeker");
        return service.updateJobSeeker(id, req);
    }

    @DeleteMapping("/{id}")
    public Mono<Profile> deleteJobSeeker(
            @PathVariable Long id,
            @RequestHeader String delFlag) {
        log.info("JobSeekerController: deleteJobSeeker");
        return service.deleteJobSeeker(id, delFlag);
    }
}
