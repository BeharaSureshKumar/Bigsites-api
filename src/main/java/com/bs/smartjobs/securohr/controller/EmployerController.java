package com.bs.smartjobs.securohr.controller;

import com.bs.smartjobs.securohr.dto.EmployerReq;
import com.bs.smartjobs.securohr.model.Employer;
import com.bs.smartjobs.securohr.service.EmployerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/employers")
@Slf4j
public class EmployerController {
    @Autowired
    private EmployerService service;

    @GetMapping("")
    public Flux<Employer> getEmployers () {
        log.info("EmployerController: getEmployers");
        return service.getEmployers();
    }

    @GetMapping("active")
    public Flux<Employer> findAllActiveEmployer() {
        log.info("EmployerController: findAllActiveEmployer");
        return service.findAllActiveEmployer();
    }

    @GetMapping("inactive")
    public Flux<Employer> findAllInactiveEmployer() {
        log.info("EmployerController: findAllInactiveEmployer");
        return service.findAllInactiveEmployer();
    }

    @GetMapping("/{id}")
    public Mono<Employer> findById(@PathVariable Long id) {
        log.info("EmployerController: findById({})", id);
        return service.findById(id);
    }

    @PostMapping("")
    public Mono<Employer> createEmployer(@RequestBody EmployerReq req) {
        log.info("EmployerController: createEmployer");
        return service.createEmployer(req);
    }

    @PatchMapping("/{id}")
    public Mono<Employer> updateEmployer(
            @PathVariable Long id,
            @RequestBody EmployerReq req) {
        log.info("EmployerController: updateEmployer");
        return service.updateEmployer(id, req);
    }

    @DeleteMapping("/{id}")
    public Mono<Employer> deleteEmployer(
            @PathVariable Long id,
            @RequestHeader String delFlag) {
        log.info("EmployerController: deleteEmployer");
        return service.deleteEmployer(id, delFlag);
    }
}
