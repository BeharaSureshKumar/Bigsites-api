package com.bs.smartjobs.securohr.controller;

import com.bs.smartjobs.securohr.dto.OrganizationReq;
import com.bs.smartjobs.securohr.model.Organization;
import com.bs.smartjobs.securohr.service.OrganizationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/organizations")
@Slf4j
public class OrganizationController {
    @Autowired
    private OrganizationService service;

    @GetMapping("")
    public Flux<Organization> getOrganizations () {
        log.info("OrganizationController: getOrganizations");
        return service.getOrganizations();
    }

    @GetMapping("active")
    public Flux<Organization> findAllActiveOrganization() {
        log.info("OrganizationController: findAllActiveOrganization");
        return service.findAllActiveOrganization();
    }

    @GetMapping("inactive")
    public Flux<Organization> findAllInactiveOrganization() {
        log.info("OrganizationController: findAllInactiveOrganization");
        return service.findAllInactiveOrganization();
    }

    @GetMapping("/{id}")
    public Mono<Organization> findById(@PathVariable Long id) {
        log.info("OrganizationController: findById({})", id);
        return service.findById(id);
    }

    @PostMapping("")
    public Mono<Organization> createOrganization(@RequestBody OrganizationReq req) {
        log.info("OrganizationController: createOrganization");
        return service.createOrganization(req);
    }

    @PatchMapping("/{id}")
    public Mono<Organization> updateOrganization(
            @PathVariable Long id,
            @RequestBody OrganizationReq req) {
        log.info("OrganizationController: updateOrganization");
        return service.updateOrganization(id, req);
    }

    @DeleteMapping("/{id}")
    public Mono<Organization> deleteOrganization(
            @PathVariable Long id,
            @RequestHeader String delFlag) {
        log.info("OrganizationController: deleteOrganization");
        return service.deleteOrganization(id, delFlag);
    }
}
