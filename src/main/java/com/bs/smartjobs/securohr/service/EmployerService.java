package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.EmployerReq;
import com.bs.smartjobs.securohr.model.Employer;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EmployerService {
    Flux<Employer> getEmployers();
    Flux<Employer> findAllActiveEmployer();
    Flux<Employer> findAllInactiveEmployer();
    Mono<Employer> findById(Long id);
    Mono<Employer> createEmployer(EmployerReq req);
    Mono<Employer> updateEmployer(Long id, EmployerReq req);
    Mono<Employer> deleteEmployer(Long id, String deleteFlag);
}
