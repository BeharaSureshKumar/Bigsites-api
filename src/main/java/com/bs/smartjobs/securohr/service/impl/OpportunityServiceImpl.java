package com.bs.smartjobs.securohr.service.impl;


import com.bs.smartjobs.securohr.dto.OpportunityReq;
import com.bs.smartjobs.securohr.exception.NotFoundException;
import com.bs.smartjobs.securohr.mapper.OpportunityMapper;
import com.bs.smartjobs.securohr.model.Opportunity;
import com.bs.smartjobs.securohr.repository.OpportunityRepository;
import com.bs.smartjobs.securohr.service.OpportunityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Service
@Slf4j
public class OpportunityServiceImpl  implements OpportunityService {

    private final OpportunityRepository repository;
    private final OpportunityMapper opportunityMapper;
    @Autowired
    public OpportunityServiceImpl(OpportunityRepository repository, OpportunityMapper opportunityMapper) {
        this.repository = repository;
        this.opportunityMapper = opportunityMapper;
    }

    @Override
    public Flux<Opportunity> getOpportunitys() {
        log.info("OpportunityServiceImpl:: getJobSeekers");
        return Flux.fromIterable(repository.findAll());
    }

    @Override
    public Mono<Opportunity> findById(Long id) {
        log.info("OpportunityServiceImpl:: findById({})", id);
        return Mono.justOrEmpty(repository.findById(id)).
                switchIfEmpty(Mono.error(new NotFoundException("Profile not found with id: " + id)));
    }

    @Override
    public Mono<Opportunity> createOpportunity(OpportunityReq req) {
        log.info("OpportunityServiceImpl:: createOpportunity");

        // Mapper auto-sets createDate using expression
        Opportunity opportunity = opportunityMapper.opportunityReqToOpportunity(req);

        log.info("OpportunityServiceImpl:: createOpportunity - Opportunity prepared for save");

        // Save to database
        Opportunity savedOpportunity = repository.save(opportunity);
        log.info("OpportunityServiceImpl:: createOpportunity - Opportunity saved successfully with id: {}",
                savedOpportunity.getOppurtunityId());

        return Mono.just(savedOpportunity);
    }

    @Override
    public Mono<Opportunity> updateOpportunity(Long id, OpportunityReq req) {
        log.info("OpportunityServiceImpl:: updateOpportunity({})", id);

        // Validate opportunity exists
        Optional<Opportunity> opportunityOpt = repository.findById(id);
        if (opportunityOpt.isEmpty()) {
            log.error("OpportunityServiceImpl:: updateOpportunity - Opportunity not found with id: {}", id);
            return Mono.error(new NotFoundException("Opportunity not found with id: " + id));
        }

        Opportunity opportunity = opportunityOpt.get();

        // Use mapper to update all fields (ignores null values and preserves createDate)
        opportunityMapper.updateOpportunityFromReq(req, opportunity);

        log.info("OpportunityServiceImpl:: updateOpportunity - Opportunity prepared for update with id: {}", id);

        // Save to database
        Opportunity savedOpportunity = repository.save(opportunity);
        log.info("OpportunityServiceImpl:: updateOpportunity - Opportunity updated successfully with id: {}",
                savedOpportunity.getOppurtunityId());

        return Mono.just(savedOpportunity);
    }

    @Override
    public Mono<Opportunity> deleteOpportunity(Long id, String deleteFlag) {
        return null;
    }
}
