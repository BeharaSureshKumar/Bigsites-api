package com.bs.smartjobs.securohr.controller;

import com.bs.smartjobs.securohr.dto.JobDescriptionReq;
import com.bs.smartjobs.securohr.model.JobDescription;
import com.bs.smartjobs.securohr.service.JobDescriptionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/jds")
@Slf4j
public class JobDescriptionController {
    @Autowired
    private JobDescriptionService service;

    @GetMapping("")
    public Flux<JobDescription> getJobDescriptions () {
        log.info("JobDescriptionController: getJobDescriptions");
        return service.getJobDescriptions();
    }

    @GetMapping("active")
    public Flux<JobDescription> findAllActiveJobDescriptions() {
        log.info("JobDescriptionController: findAllActiveJobDescriptions");
        return service.findAllActiveJobDescriptions();
    }

    @GetMapping("inactive")
    public Flux<JobDescription> findAllInactiveJobDescriptions() {
        log.info("JobDescriptionController: findAllInactiveJobDescriptions");
        return service.findAllInactiveJobDescriptions();
    }

    @GetMapping("/emp/{empId}")
    public Flux<JobDescription> findAllActiveJobDescriptionsByEmpId(@PathVariable Long empId) {
        log.info("JobDescriptionController: findAllActiveJobDescriptionsByEmpId({})", empId);
        return service.findAllActiveJobDescriptionsByEmpId(empId);
    }

    @GetMapping("/{id}")
    public Mono<JobDescription> findById(@PathVariable Long id) {
        log.info("JobDescriptionController: findById({})", id);
        return service.findById(id);
    }

    @PostMapping("")
    public Mono<JobDescription> createJobDescription(@RequestBody JobDescriptionReq req) {
        log.info("JobDescriptionController: createJobDescription");
        return service.createJobDescription(req);
    }

    @PatchMapping("/{id}")
    public Mono<JobDescription> updateJobDescription(
            @PathVariable Long id,
            @RequestBody JobDescriptionReq req) {
        log.info("JobDescriptionController: updateJobDescription");
        return service.updateJobDescription(id, req);
    }

    @DeleteMapping("/{id}")
    public Mono<JobDescription> deleteJobDescription(
            @PathVariable Long id,
            @RequestHeader String delFlag) {
        log.info("JobDescriptionController: deleteJobDescription");
        return service.deleteJobDescription(id, delFlag);
    }
}
