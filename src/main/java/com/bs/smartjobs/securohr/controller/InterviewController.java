package com.bs.smartjobs.securohr.controller;

import com.bs.smartjobs.securohr.dto.InterviewReq;
import com.bs.smartjobs.securohr.model.Interview;
import com.bs.smartjobs.securohr.service.InterviewService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/interview")
@Slf4j
public class InterviewController {
    @Autowired
    private InterviewService service;

    @GetMapping("")
    public Flux<Interview> getAllSchedules() {
        log.info("InterviewController: getAllSchedules");
        return service.getInterviews();
    }
    
    @PostMapping("")
    public Mono<Interview> createInterview(@RequestBody InterviewReq req) {
        log.info("InterviewController: createInterview");
        return service.createInterview(req);
    }

    @GetMapping("/{id}")
    public Mono<Interview> findById(@PathVariable Long id) {
        log.info("InterviewController: findById({})", id);
        return service.findById(id);
    }
}
