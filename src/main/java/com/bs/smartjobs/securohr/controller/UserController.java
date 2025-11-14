package com.bs.smartjobs.securohr.controller;

import com.bs.smartjobs.securohr.dto.UserReq;
import com.bs.smartjobs.securohr.dto.UserResp;
import com.bs.smartjobs.securohr.model.User;
import com.bs.smartjobs.securohr.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/users")
@Slf4j
public class UserController {
    @Autowired
    private UserService service;

    @GetMapping("")
    public Flux<User> getUsers () {
        log.info("UserController: getUsers");
        return service.getUsers();
    }

    @GetMapping("active")
    public Flux<User> findAllActiveUser() {
        log.info("UserController: findAllActiveUser");
        return service.findAllActiveUser();
    }

    @GetMapping("inactive")
    public Flux<User> findAllInactiveUser() {
        log.info("UserController: findAllInactiveUser");
        return service.findAllInactiveUser();
    }

    @GetMapping("cred")
    public Mono<UserResp> findActiveUserByCreds(@RequestHeader String credentials) {
        log.info("UserController: findActiveUserByCreds({})", credentials);
        return service.findActiveUserByCreds(credentials);
    }

    @GetMapping("testlist")
    public Flux<User> findListUser() {
        log.info("UserController: findListUser");
        return service.findListUser();
    }

    @GetMapping("/{id}")
    public Mono<User> findUserById(@PathVariable Long id) {
        log.info("UserController: findUserById({})", id);
        return service.findUserById(id);
    }

    @GetMapping("/email/{email}")
    public Mono<User> findUserByEmail(@PathVariable String email) {
        log.info("UserController: findUserByEmail({})", email);
        return service.findUserByEmail(email);
    }

    @PostMapping("")
    public Mono<User> createUser(@RequestBody UserReq req) {
        log.info("UserController: createUser");
        return service.createUser(req);
    }

    @PatchMapping("/{id}")
    public Mono<User> updateUser(
            @PathVariable Long id,
            @RequestBody UserReq req) {
        log.info("UserController: updateUser");
        return service.updateUser(id, req);
    }

    @DeleteMapping("/{id}")
    public Mono<User> deleteUser(
            @PathVariable Long id,
            @RequestHeader String delFlag) {
        log.info("UserController: deleteUser");
        return service.deleteUser(id, delFlag);
    }
}
