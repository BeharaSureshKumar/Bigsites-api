package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.OrganizationReq;
import com.bs.smartjobs.securohr.model.Organization;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OrganizationService {
    Flux<Organization> getOrganizations();
    Flux<Organization> findAllActiveOrganization();
    Flux<Organization> findAllInactiveOrganization();
    Mono<Organization> findById(Long id);
    Mono<Organization> createOrganization(OrganizationReq req);
    Mono<Organization> updateOrganization(Long id, OrganizationReq req);
    Mono<Organization> deleteOrganization(Long id, String deleteFlag);
}
