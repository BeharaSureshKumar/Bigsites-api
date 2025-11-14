package com.bs.smartjobs.securohr.service.impl;

import com.bs.smartjobs.securohr.dto.JobDescriptionReq;
import com.bs.smartjobs.securohr.model.JobDescription;
import com.bs.smartjobs.securohr.repository.JobDescriptionRepository;
import com.bs.smartjobs.securohr.service.JobDescriptionService;
import com.bs.smartjobs.securohr.util.AppUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
public class JobDescriptionServiceImpl implements JobDescriptionService {
    @Autowired
    private JobDescriptionRepository repository;

    @Override
    public Flux<JobDescription> getJobDescriptions() {
        log.info("JobDescriptionServiceImpl:: getJobDescriptions");
        return Flux.fromIterable(repository.findAll());
    }

    @Override
    public Flux<JobDescription> findAllActiveJobDescriptions() {
        log.info("JobDescriptionServiceImpl:: findAllActiveJobDescriptions");
        return Flux.fromIterable(repository.findAllActiveOrInactiveJdRecs("N"));
    }

    @Override
    public Flux<JobDescription> findAllInactiveJobDescriptions() {
        log.info("JobDescriptionServiceImpl:: findAllInactiveJobDescriptions");
        return Flux.fromIterable(repository.findAllActiveOrInactiveJdRecs("Y"));
    }

    @Override
    public Flux<JobDescription> findAllActiveJobDescriptionsByEmpId(Long empId) {
        log.info("JobDescriptionServiceImpl:: findAllActiveJobDescriptionsByEmpId({})", empId);
        return Flux.fromIterable(repository.findAllActiveJdRecsByEmp(empId));
    }

    @Override
    public Mono<JobDescription> findById(Long id) {
        log.info("JobDescriptionServiceImpl:: findById({})", id);
        return Mono.justOrEmpty(repository.findById(id));
    }

    @Override
    public Mono<JobDescription> createJobDescription(JobDescriptionReq req) {
        log.info("JobDescriptionServiceImpl:: createJobDescription");
        JobDescription jd = new JobDescription();
        setJd(jd, req, "I");
        return Mono.justOrEmpty(jd);
    }

    @Override
    public Mono<JobDescription> updateJobDescription(Long id, JobDescriptionReq req) {
        log.info("JobDescriptionServiceImpl:: updateJobDescription({})", id);
        JobDescription jd = null;
        Optional<JobDescription> jdOpt = repository.findById(id);
        if (jdOpt.isPresent()) {
            jd = jdOpt.get();
            setJd(jd, req, "U");
        }
        return Mono.justOrEmpty(jd);
    }

    @Override
    public Mono<JobDescription> deleteJobDescription(Long id, String delFlag) {
        log.info("JobDescriptionServiceImpl:: deleteJobDescription({})", id);
        JobDescription jd = null;
        Optional<JobDescription> jdOpt = repository.findById(id);
        if (jdOpt.isPresent()) {
            jd = jdOpt.get();
            jd.setEmpJdelFlag(delFlag);
            jd.setEmpJdModOn(LocalDateTime.now());
            repository.save(jd);
        }
        return Mono.justOrEmpty(jd);
    }

    public void setJd(JobDescription jd, JobDescriptionReq req, String pMode) {
        if (null != req.getEmpJdCd())
            jd.setEmpJdCd(req.getEmpJdCd());
        if (null != req.getEmpId() && 0L < req.getEmpId())
            jd.setEmpId(req.getEmpId());
        if (null != req.getEmpJdDesc())
            jd.setEmpJdDesc(req.getEmpJdDesc());
        if (null != req.getEmpJdRemark())
            jd.setEmpJdRemark(req.getEmpJdRemark());
        if (null != req.getEmpJdDesignation())
            jd.setEmpJdDesignation(req.getEmpJdDesignation());
        if (null != req.getEmpJdLocation())
            jd.setEmpJdLocation(req.getEmpJdLocation());
        if (null != req.getEmpJdAvailPositions() && 0L < req.getEmpJdAvailPositions())
            jd.setEmpJdAvailPositions(req.getEmpJdAvailPositions());
        if (null != req.getEmpJdTotalPositions() && 0L < req.getEmpJdTotalPositions())
            jd.setEmpJdTotalPositions(req.getEmpJdTotalPositions());
        if (null != req.getEmpJdSubOn())
            jd.setEmpJdSubOn(AppUtils.INSTANCE.stringToDate(req.getEmpJdSubOn()));
        if (null != req.getEmpJdApprOn())
            jd.setEmpJdApprOn(AppUtils.INSTANCE.stringToDate(req.getEmpJdApprOn()));
        if (StringUtils.equals(pMode, "I"))
            jd.setEmpJdelFlag("N");

        jd.setEmpJdModOn(LocalDateTime.now());
        repository.save(jd);
    }
}
