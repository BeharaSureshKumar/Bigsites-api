package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.OpportunitySelectionReq;
import com.bs.smartjobs.securohr.model.OpportunitySelection;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OpportunitySelectionService {

    Flux<OpportunitySelection> getOpportunitySelection();
    Mono<OpportunitySelection> findById(Long id);
    Mono<OpportunitySelection> createOpportunitySelection(OpportunitySelectionReq req);
    Mono<OpportunitySelection> updateOpportunity(Long id, OpportunitySelectionReq req);
    Mono<OpportunitySelection> deleteOpportunity(Long id, String deleteFlag);

}
