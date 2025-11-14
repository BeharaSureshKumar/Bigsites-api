package com.bs.smartjobs.securohr.controller;


import com.bs.smartjobs.securohr.dto.OpportunitySelectionReq;
import com.bs.smartjobs.securohr.model.OpportunitySelection;
import com.bs.smartjobs.securohr.service.OpportunitySelectionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/oppurtunity-selection")
@Slf4j
public class OpportunitySelectionController {
    @Autowired
    private OpportunitySelectionService service;

    @GetMapping("")
    public Flux<OpportunitySelection> getOpportunitySelection () {
        log.info("OpportunitySelectionController: getOpportunitys");
        return service.getOpportunitySelection();
    }
    
    @PostMapping("")
    public Mono<OpportunitySelection> createOpportunitySelection(@RequestBody OpportunitySelectionReq req) {
        log.info("OpportunitySelectionController: createOpportunitySelection");
        return service.createOpportunitySelection(req);
    }

    @GetMapping("/{id}")
    public Mono<OpportunitySelection> findById(@PathVariable Long id) {
        log.info("OpportunitySelectionController: findById({})", id);
        return service.findById(id);
    }
}
