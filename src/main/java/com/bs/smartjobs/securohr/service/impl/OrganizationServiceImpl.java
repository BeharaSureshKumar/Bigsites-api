package com.bs.smartjobs.securohr.service.impl;

import com.bs.smartjobs.securohr.dto.OrganizationReq;
import com.bs.smartjobs.securohr.dto.UserReq;
import com.bs.smartjobs.securohr.model.Organization;
import com.bs.smartjobs.securohr.model.User;
import com.bs.smartjobs.securohr.repository.OrganizationRepository;
import com.bs.smartjobs.securohr.service.OrganizationService;
import com.bs.smartjobs.securohr.service.UserService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
public class OrganizationServiceImpl implements OrganizationService {
    @Autowired
    private OrganizationRepository repository;

    @Autowired
    private UserService userService;

    @Override
    public Flux<Organization> getOrganizations() {
        log.info("OrganizationServiceImpl:: getOrganizations");
        return Flux.fromIterable(repository.findAll());
    }

    @Override
    public Flux<Organization> findAllActiveOrganization() {
        log.info("OrganizationServiceImpl:: findAllActiveOrganization");
        return Flux.fromIterable(repository.findAllActiveOrInactiveOrganization("N"));
    }

    @Override
    public Flux<Organization> findAllInactiveOrganization() {
        log.info("OrganizationServiceImpl:: findAllInactiveOrganization");
        return Flux.fromIterable(repository.findAllActiveOrInactiveOrganization("Y"));
    }

    @Override
    public Mono<Organization> findById(Long id) {
        log.info("OrganizationServiceImpl:: findById({})", id);
        return Mono.justOrEmpty(repository.findById(id));
    }

    @Override
    public Mono<Organization> createOrganization(OrganizationReq req) {
        log.info("OrganizationServiceImpl:: createOrganization");
        Organization org = new Organization();
        setOrg(org, req, "I");
        return Mono.justOrEmpty(org);
    }

    @Override
    public Mono<Organization> updateOrganization(Long id, OrganizationReq req) {
        log.info("OrganizationServiceImpl:: updateOrganization({})", id);
        Organization org = null;
        Optional<Organization> orgOpt = repository.findById(id);
        if (orgOpt.isPresent()) {
            org = orgOpt.get();
            setOrg(org, req, "U");
        }
        return Mono.justOrEmpty(org);
    }

    @Override
    public Mono<Organization> deleteOrganization(Long id, String delFlag) {
        log.info("OrganizationServiceImpl:: deleteOrganization({})", id);
        Organization org = null;
        Optional<Organization> orgOpt = repository.findById(id);
        if (orgOpt.isPresent()) {
            org = orgOpt.get();
            org.setOrgDelFlag(delFlag);
            org.setOrgModOn(LocalDateTime.now());
            repository.save(org);
        }
        return Mono.justOrEmpty(org);
    }

    @Transactional
    public void setOrg(Organization org, OrganizationReq req, String pMode) {
        if (StringUtils.equalsIgnoreCase(pMode, "I")) { // Create
            UserReq userReq = new UserReq(
                    req.getOrgEmail(),
                    req.getOrgPass(), "O"
            );
            Mono<User> user = userService.createUser(userReq);
            org.setOrgUserId(Objects.requireNonNull(user.block()).getUserId());
        } else if (StringUtils.equalsIgnoreCase(pMode, "U")) {  // Update
            if ((null != req.getOrgEmail() || null != req.getOrgPass())) {
                Mono<User> user = userService.findUserById(org.getOrgUserId());
                String usrEmail = (null == req.getOrgEmail()
                                    ? Objects.requireNonNull(user.block()).getUserEmail()
                                    : req.getOrgEmail());
                String usrPass = (null == req.getOrgPass()
                                    ? Objects.requireNonNull(user.block()).getUserPass()
                                    : req.getOrgPass());
                userService.updateUser(org.getOrgUserId(), new UserReq(usrEmail, usrPass, "O"));
            }
        }

        if (null != req.getOrgCd())
            org.setOrgCd(req.getOrgCd());
        if (null != req.getOrgNm())
            org.setOrgNm(req.getOrgNm());
        if (null != req.getOrgAddr())
            org.setOrgAddr(req.getOrgAddr());
        if (null != req.getOrgDist())
            org.setOrgDist(req.getOrgDist());
        if (null != req.getOrgState())
            org.setOrgState(req.getOrgState());
        if (null != req.getOrgPin())
            org.setOrgPin(req.getOrgPin());
        if (StringUtils.equals(pMode, "I"))
            org.setOrgDelFlag("N");

        org.setOrgModOn(LocalDateTime.now());
        repository.save(org);
    }
}
