package com.bs.smartjobs.securohr.service.impl;


import com.bs.smartjobs.securohr.dto.OpportunitySelectionReq;
import com.bs.smartjobs.securohr.exception.NotFoundException;
import com.bs.smartjobs.securohr.mapper.OpportunitySelectionMapper;
import com.bs.smartjobs.securohr.model.OpportunitySelection;
import com.bs.smartjobs.securohr.repository.OpportunitySelectionRepository;
import com.bs.smartjobs.securohr.service.OpportunitySelectionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Service
@Slf4j
public class OpportunitySelectionServiceImpl implements OpportunitySelectionService {

    private final OpportunitySelectionRepository repository;
    private final OpportunitySelectionMapper opportunitySelectionMapper;
    @Autowired
        public OpportunitySelectionServiceImpl(OpportunitySelectionRepository repository, OpportunitySelectionMapper opportunitySelectionMapper) {
        this.repository = repository;
        this.opportunitySelectionMapper = opportunitySelectionMapper;
    }

    @Override
    public Flux<OpportunitySelection> getOpportunitySelection() {
        log.info("OpportunitySelectionServiceImpl:: getOpportunitySelection");
        return Flux.fromIterable(repository.findAll());
    }

    @Override
    public Mono<OpportunitySelection> findById(Long id) {
        log.info("OpportunitySelectionServiceImpl:: findById({})", id);
        return Mono.justOrEmpty(repository.findById(id)).
                switchIfEmpty(Mono.error(new NotFoundException("Profile not found with id: " + id)));
    }


    @Override
    public Mono<OpportunitySelection> updateOpportunity(Long id, OpportunitySelectionReq req) {
        return null;
    }

    @Override
    public Mono<OpportunitySelection> createOpportunitySelection(OpportunitySelectionReq req) {
        log.info("OpportunitySelectionServiceImpl:: createOpportunitySelection");
       OpportunitySelection opportunity = opportunitySelectionMapper.toEntity(req);
        OpportunitySelection save = repository.save(opportunity);
        return Mono.justOrEmpty(save);
    }



    @Override
    public Mono<OpportunitySelection> deleteOpportunity(Long id, String deleteFlag) {
        return null;
    }
}
