package com.bs.smartjobs.securohr.service.impl;

import com.bs.smartjobs.securohr.dto.EmployerReq;
import com.bs.smartjobs.securohr.dto.UserReq;
import com.bs.smartjobs.securohr.model.Employer;
import com.bs.smartjobs.securohr.model.User;
import com.bs.smartjobs.securohr.repository.EmployerRepository;
import com.bs.smartjobs.securohr.repository.UserRepository;
import com.bs.smartjobs.securohr.service.EmployerService;
import com.bs.smartjobs.securohr.service.UserService;
import com.bs.smartjobs.securohr.exception.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
public class EmployerServiceImpl implements EmployerService {
    @Autowired
    private EmployerRepository repository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Override
    public Flux<Employer> getEmployers() {
        log.info("EmployerServiceImpl:: getEmployers");
        return Flux.fromIterable(repository.findAll());
    }

    @Override
    public Flux<Employer> findAllActiveEmployer() {
        log.info("EmployerServiceImpl:: findAllActiveEmployer");
        return Flux.fromIterable(repository.findAllActiveOrInactiveEmployer("N"));
    }

    @Override
    public Flux<Employer> findAllInactiveEmployer() {
        log.info("EmployerServiceImpl:: findAllInactiveEmployer");
        return Flux.fromIterable(repository.findAllActiveOrInactiveEmployer("Y"));
    }

    @Override
    public Mono<Employer> findById(Long id) {
        log.info("EmployerServiceImpl:: findById({})", id);
        return Mono.justOrEmpty(repository.findById(id));
    }

    @Transactional
    @Override
    public Mono<Employer> createEmployer(EmployerReq req) {
        log.info("EmployerServiceImpl:: createEmployer");

        // Validate that empUserId is provided
        if (req == null || req.getEmpUserId() == null || req.getEmpUserId() <= 0) {
            log.error("EmployerServiceImpl:: createEmployer - empUserId is required");
            return Mono.error(new IllegalArgumentException("empUserId is required"));
        }

        log.info("EmployerServiceImpl:: createEmployer - Validating user with id: {}", req.getEmpUserId());

        // Step 1: Validate user exists, is active, and has userType = 'E' in a single query
        Optional<User> userOpt = userRepository.findUserByIdAndType(req.getEmpUserId(), "E");
        if (userOpt.isEmpty()) {
            log.error("EmployerServiceImpl:: createEmployer - Employer user not found with id: {}", req.getEmpUserId());
            return Mono.error(new NotFoundException("Employer user not found or user is not of type E"));
        }

        User user = userOpt.get();
        log.info("EmployerServiceImpl:: createEmployer - User validated successfully: {}", user.getUserId());

        // Step 2: Create new Employer entity
        Employer emp = new Employer();

        // Step 3: Set the user relationship
        emp.setEmpUser(user);

        // Step 4: Set employer fields from request
        if (null != req.getEmpCd())
            emp.setEmpCd(req.getEmpCd());
        if (null != req.getEmpNm())
            emp.setEmpNm(req.getEmpNm());
        if (null != req.getEmpAddress())
            emp.setEmpAddress(req.getEmpAddress());
        if (null != req.getEmpDistrict())
            emp.setEmpDistrict(req.getEmpDistrict());
        if (null != req.getEmpState())
            emp.setEmpState(req.getEmpState());
        if (null != req.getEmpPin())
            emp.setEmpPin(req.getEmpPin());
        if (null != req.getEmpEmail())
            emp.setEmpEmail(req.getEmpEmail());
        if (null != req.getEmpMob())
            emp.setEmpMob(req.getEmpMob());
        if (null != req.getEmpIncharge())
            emp.setEmpIncharge(req.getEmpIncharge());

        // Set default values
        emp.setEmpDeleteFlag("N");
        emp.setEmpApprovalFlag("N");
        emp.setEmpCreateDate(LocalDateTime.now());

        log.info("EmployerServiceImpl:: createEmployer - Employer prepared for save - UserId: {}",
                emp.getEmpUser().getUserId());

        // Step 5: Save to database
        log.info("EmployerServiceImpl:: createEmployer - Saving employer to database");
        Employer savedEmp = repository.save(emp);
        log.info("EmployerServiceImpl:: createEmployer - Employer saved successfully with id: {}",
                savedEmp.getEmpId());

        return Mono.just(savedEmp);
    }

    @Transactional
    @Override
    public Mono<Employer> updateEmployer(Long id, EmployerReq req) {
        log.info("EmployerServiceImpl:: updateEmployer({})", id);

        // Validate employer exists
        Optional<Employer> empOpt = repository.findById(id);
        if (empOpt.isEmpty()) {
            log.error("EmployerServiceImpl:: updateEmployer - Employer not found with id: {}", id);
            return Mono.error(new NotFoundException("Employer not found with id: " + id));
        }

        Employer emp = empOpt.get();

        // If empUserId is provided in request, validate it
        if (req.getEmpUserId() != null && req.getEmpUserId() > 0) {
            log.info("EmployerServiceImpl:: updateEmployer - Validating user with id: {}", req.getEmpUserId());

            // Validate user exists with type 'E'
            Optional<User> userOpt = userRepository.findUserByIdAndType(req.getEmpUserId(), "E");
            if (userOpt.isEmpty()) {
                log.error("EmployerServiceImpl:: updateEmployer - Employer user not found with id: {}", req.getEmpUserId());
                return Mono.error(new NotFoundException("Employer user not found or user is not of type E"));
            }

            User user = userOpt.get();
            log.info("EmployerServiceImpl:: updateEmployer - User validated successfully: {}", user.getUserId());
            emp.setEmpUser(user);
        }

        // Update employer fields
        if (null != req.getEmpCd())
            emp.setEmpCd(req.getEmpCd());
        if (null != req.getEmpNm())
            emp.setEmpNm(req.getEmpNm());
        if (null != req.getEmpAddress())
            emp.setEmpAddress(req.getEmpAddress());
        if (null != req.getEmpDistrict())
            emp.setEmpDistrict(req.getEmpDistrict());
        if (null != req.getEmpState())
            emp.setEmpState(req.getEmpState());
        if (null != req.getEmpPin())
            emp.setEmpPin(req.getEmpPin());
        if (null != req.getEmpEmail())
            emp.setEmpEmail(req.getEmpEmail());
        if (null != req.getEmpMob())
            emp.setEmpMob(req.getEmpMob());
        if (null != req.getEmpIncharge())
            emp.setEmpIncharge(req.getEmpIncharge());
        if (null != req.getEmpDeleteFlag())
            emp.setEmpDeleteFlag(req.getEmpDeleteFlag());
        if (null != req.getEmpApprovalFlag())
            emp.setEmpApprovalFlag(req.getEmpApprovalFlag());

        log.info("EmployerServiceImpl:: updateEmployer - Employer prepared for update with id: {}", id);

        // Save to database
        log.info("EmployerServiceImpl:: updateEmployer - Saving employer to database");
        Employer savedEmp = repository.save(emp);
        log.info("EmployerServiceImpl:: updateEmployer - Employer updated successfully with id: {}", savedEmp.getEmpId());

        return Mono.just(savedEmp);
    }

    @Override
    public Mono<Employer> deleteEmployer(Long id, String delFlag) {
        log.info("EmployerServiceImpl:: deleteEmployer({})", id);
        Employer emp = null;
        Optional<Employer> empOpt = repository.findById(id);
        if (empOpt.isPresent()) {
            emp = empOpt.get();
            emp.setEmpDeleteFlag(delFlag);
           // emp.setEmpModOn(LocalDateTime.now()); emp wont be modified so commenting this for now
            repository.save(emp);
        }
        return Mono.justOrEmpty(emp);
    }
}
