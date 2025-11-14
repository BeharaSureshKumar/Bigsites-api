package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.OpportunityReq;
import com.bs.smartjobs.securohr.model.Opportunity;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OpportunityService {

    Flux<Opportunity> getOpportunitys();
    Mono<Opportunity> findById(Long id);
    Mono<Opportunity> createOpportunity(OpportunityReq req);
    Mono<Opportunity> updateOpportunity(Long id, OpportunityReq req);
    Mono<Opportunity> deleteOpportunity(Long id, String deleteFlag);

}
