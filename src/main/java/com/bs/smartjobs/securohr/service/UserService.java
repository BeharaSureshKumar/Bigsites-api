package com.bs.smartjobs.securohr.service;

import com.bs.smartjobs.securohr.dto.UserReq;
import com.bs.smartjobs.securohr.dto.UserResp;
import com.bs.smartjobs.securohr.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {
    Flux<User> getUsers();
    Flux<User> findAllActiveUser();
    Flux<User> findAllInactiveUser();
    Mono<User> findUserById(Long id);
    Mono<User> findUserByEmail(String email);
    Mono<UserResp> findActiveUserByCreds(String credentials);
    Mono<User> createUser(UserReq req);
    Mono<User> updateUser(Long id, UserReq req);
    Mono<User> deleteUser(Long id, String deleteFlag);
    Flux<User> findListUser();
}
