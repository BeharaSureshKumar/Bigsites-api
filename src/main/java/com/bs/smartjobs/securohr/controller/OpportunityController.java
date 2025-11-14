package com.bs.smartjobs.securohr.controller;

import com.bs.smartjobs.securohr.dto.OpportunityReq;
import com.bs.smartjobs.securohr.model.Opportunity;
import com.bs.smartjobs.securohr.service.OpportunityService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/oppurtunity")
@Slf4j
public class OpportunityController {
    @Autowired
    private OpportunityService service;

    @GetMapping("")
    public Flux<Opportunity> getOpportunitys () {
        log.info("OpportunityController: getOpportunitys");
        return service.getOpportunitys();
    }
    
    @PostMapping("")
    public Mono<Opportunity> createOpportunity(@Valid @RequestBody OpportunityReq req) {
        log.info("OpportunityController: createOpportunity");
        return service.createOpportunity(req);
    }

    @GetMapping("/{id}")
    public Mono<Opportunity> findById(@PathVariable Long id) {
        log.info("OpportunityController: findById({})", id);
        return service.findById(id);
    }

    @PatchMapping("/{id}")
    public Mono<Opportunity> updateOpportunity(
            @PathVariable Long id,
            @Valid @RequestBody OpportunityReq req) {
        log.info("OpportunityController: updateOpportunity({})", id);
        return service.updateOpportunity(id, req);
    }
}
