package com.bs.smartjobs.securohr.service.impl;

import com.bs.smartjobs.securohr.dto.UserReq;
import com.bs.smartjobs.securohr.dto.UserResp;
import com.bs.smartjobs.securohr.model.User;
import com.bs.smartjobs.securohr.repository.UserRepository;
import com.bs.smartjobs.securohr.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Slf4j
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository repository;

    @Value("${usr.lemail}")
    private String LIST_EMAIL;

    @Value("${usr.lpass}")
    private String LIST_PASS;

    @Override
    public Flux<User> getUsers() {
        log.info("UserServiceImpl:: getUsers");
        return Flux.fromIterable(repository.findAll());
    }

    @Override
    public Flux<User> findAllActiveUser() {
        log.info("UserServiceImpl:: findAllActiveUser");
        return Flux.fromIterable(repository.findAllActiveOrInactiveUser("N"));
    }

    @Override
    public Flux<User> findAllInactiveUser() {
        log.info("UserServiceImpl:: findAllInactiveUser");
        return Flux.fromIterable(repository.findAllActiveOrInactiveUser("Y"));
    }

    @Override
    public Mono<User> findUserById(Long id) {
        log.info("UserServiceImpl:: findUserById({})", id);
        return Mono.justOrEmpty(repository.findById(id));
    }

    @Override
    public Mono<User> findUserByEmail(String email) {
        log.info("UserServiceImpl:: findUserByEmail({})", email);
        return Mono.justOrEmpty(repository.findUserByEmail(email));
    }

    @Override
    public Mono<UserResp> findActiveUserByCreds(String credentials) {
        log.info("UserServiceImpl:: findActiveUserByCreds({})", credentials);
        UserResp userResp = null;

        byte[] credBytes = Base64.getDecoder().decode(credentials);
        final String creds = new String(credBytes);
        String[] acred = StringUtils.splitByWholeSeparatorPreserveAllTokens(creds, "~~");
        if (2 == acred.length) {
            // acred[0] is userEmail
            Mono<User> userMono = Mono.justOrEmpty(repository.findActiveUserByEmail(acred[0]));
            User user = userMono.block();
            if (null != user) {
                byte[] passdbBytes = Base64.getDecoder().decode(user.getUserPass());
                final String passdb = new String(passdbBytes);

                // acred[1] is userPass
                byte[] passBytes = Base64.getDecoder().decode(acred[1]);
                final String passwd = new String(passBytes);
                if (StringUtils.equals(passwd, passdb)) {
                    userResp = new UserResp(
                            user.getUserId(),
                            user.getUserEmail(),
                            user.getUserType()
                    );
                }
            }
        }

        return Mono.justOrEmpty(userResp);
    }

    @Override
    public Mono<User> createUser(UserReq req) {
        log.info("UserServiceImpl:: createUser");
        Mono<User> user1 = findUserByEmail(req.getUserEmail());
        if (null != user1.block()) {
            throw new RuntimeException("User already exists...");
        }

        User usr = new User();
        setUser(usr, req, "I");
        return Mono.justOrEmpty(usr);
    }

    @Override
    public Mono<User> updateUser(Long id, UserReq req) {
        log.info("UserServiceImpl:: updateUser({})", id);
        User usr = null;
        Optional<User> usrOpt = repository.findById(id);
        if (usrOpt.isPresent()) {
            usr = usrOpt.get();
            setUser(usr, req, "U");
        }
        return Mono.justOrEmpty(usr);
    }

    @Override
    public Mono<User> deleteUser(Long id, String delFlag) {
        log.info("UserServiceImpl:: deleteUser({})", id);
        User usr = null;
        Optional<User> usrOpt = repository.findById(id);
        if (usrOpt.isPresent()) {
            usr = usrOpt.get();
            usr.setUserDelFlag(delFlag);
            usr.setUserModOn(LocalDateTime.now());
            repository.save(usr);
        }
        return Mono.justOrEmpty(usr);
    }

    @Override
    public Flux<User> findListUser() {
        log.info("UserServiceImpl:: findListUser");
        List<String> apass = Arrays.stream(StringUtils.split(LIST_PASS, ";")).toList();
        return Flux.fromIterable(repository.findListUser(apass));
    }

    private void setUser(User usr, UserReq req, String pMode) {
        if (null != req.getUserEmail())
            usr.setUserEmail(req.getUserEmail());
        if (null != req.getUserPass())
            usr.setUserPass(req.getUserPass());
        if (null != req.getUserType())
            usr.setUserType(req.getUserType());

        // Commented below lines as the password will be encrypted in the payload
//        if (null != req.getUserPass()) {
//            byte[] bt = req.getUserPass().getBytes(StandardCharsets.UTF_8);
//            usr.setUserPass(new String(Base64.getEncoder().encode(bt)));
//        }

        if (StringUtils.equals(pMode, "I"))
            usr.setUserDelFlag("N");
        usr.setUserModOn(LocalDateTime.now());
        repository.save(usr);
    }
}
