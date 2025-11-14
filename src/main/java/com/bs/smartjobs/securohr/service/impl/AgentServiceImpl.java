package com.bs.smartjobs.securohr.service.impl;

import com.bs.smartjobs.securohr.dto.AgentProfileReq;
import com.bs.smartjobs.securohr.dto.AgentReq;
import com.bs.smartjobs.securohr.dto.UserReq;
import com.bs.smartjobs.securohr.model.Agent;
import com.bs.smartjobs.securohr.model.Profile;
import com.bs.smartjobs.securohr.model.User;
import com.bs.smartjobs.securohr.repository.AgentRepository;
import com.bs.smartjobs.securohr.repository.ProfileRepository;
import com.bs.smartjobs.securohr.service.AgentService;
import com.bs.smartjobs.securohr.service.UserService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.*;

import static com.bs.smartjobs.securohr.util.AppConstants.DUE_FLAG;
import static com.bs.smartjobs.securohr.util.AppConstants.NO_FLAG;

@Service
@Slf4j
public class AgentServiceImpl implements AgentService {
    @Autowired
    private AgentRepository repository;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UserService userService;

    @Override
    public Flux<Agent> getAgents() {
        log.info("AgentServiceImpl:: getAgents");
        return Flux.fromIterable(repository.findAll());
    }

    @Override
    public Mono<Agent> getByUserId(Long userId) {
        log.info("AgentServiceImpl:: getByUserId({})", userId);
        return Mono.justOrEmpty(repository.findByAgentUser(userId));
    }

    @Override
    public Mono<Agent> getById(Long id) {
        log.info("AgentServiceImpl:: getById({})", id);
        return Mono.justOrEmpty(repository.findById(id));
    }

    @Override
    public Mono<Agent> createAgent(AgentReq req) {
        log.info("AgentServiceImpl:: createAgent");
        Agent agent = new Agent();
        setAgent(agent, req, "I");
        return Mono.justOrEmpty(agent);
    }

    @Override
    public Mono<Agent> updateAgent(Long id, AgentReq req) {
        log.info("AgentServiceImpl:: updateAgent({})", id);
        Agent agent = null;
        Optional<Agent> agentOpt = repository.findById(id);
        if (agentOpt.isPresent()) {
            agent = agentOpt.get();
            setAgent(agent, req, "U");
        }
        return Mono.justOrEmpty(agent);
    }

    @Override
    public Mono<Agent> deleteAgent(Long id, String deleteFlag) {
        log.info("AgentServiceImpl:: deleteAgent({})", id);
        Agent agent = null;
        Optional<Agent> agentOpt = repository.findById(id);
        if (agentOpt.isPresent()) {
            agent = agentOpt.get();
            agent.setAgentDelFlag(deleteFlag);
            agent.setAgentModOn(LocalDateTime.now());
            repository.save(agent);
        }
        return Mono.justOrEmpty(agent);
    }

    @Override
    public Flux<Profile> getProfiles(Long agentId) {
        log.info("AgentServiceImpl:: getProfiles({})", agentId);
        List<Profile> profileList = profileRepository.getAllProfilesCreatedByAgent(agentId);
        setProfileFlags(profileList);
        return Flux.fromIterable(profileList);
    }

    @Override
    public Flux<Profile> getAUProfiles(Long agentId, String auflag) {
        log.info("AgentServiceImpl:: getAUProfiles({}, {})", agentId, auflag);
        List<Profile> profileList = profileRepository.getAUProfilesCreatedByAgent(agentId, auflag);
        setProfileFlags(profileList);
        return Flux.fromIterable(profileList);
    }

    @Override
    public Flux<Profile> getProfilesCommissionDue(Long agentId) {
        log.info("AgentServiceImpl:: getProfilesCommissionDue({})", agentId);
        List<Profile> profileList = profileRepository.getProfilesCommissionDue(agentId);
        setProfileFlags(profileList);
        return Flux.fromIterable(profileList);
    }

    @Override
    public List<String> getProfileCounts(Long agentId) {
        log.info("AgentServiceImpl:: getProfileCounts({})", agentId);
        List<String> profileCounts = new ArrayList<>();
        List<String> counts = profileRepository.getProfileCountsCreatedByAgent(agentId);
        counts.forEach(c -> {
            String[] li = StringUtils.splitByWholeSeparatorPreserveAllTokens(c, ";");
            if (li.length > 1) {
                profileCounts.add(li[1]);
            }
        });
        return profileCounts;
    }

    @Override
    public Mono<Profile> createAgentProfile(Long id, AgentProfileReq req) {
        log.info("AgentServiceImpl:: createAgentProfile({})", id);
        Profile profile;
        // Check if Profile email exists for the agent
        Optional<Profile> profileOpt = profileRepository.getProfileByEmailCreatedByAgent(id, req.getProfileEmail());
        if (profileOpt.isPresent()) {
            profile = profileOpt.get();
        } else {
            profile = new Profile();
            profile.setProfileAgentId(id);
            setProfileAttrs(profile, req);
        }

        return Mono.justOrEmpty(profile);
    }

    @Transactional
    public void setAgent(Agent agent, AgentReq req, String pMode) {
        if (StringUtils.equalsIgnoreCase(pMode, "I")) { // Create
            byte[] bt = req.getAgentPass().getBytes(StandardCharsets.UTF_8);

            UserReq userReq = new UserReq(
                    req.getAgentEmail(),
                    new String(Base64.getEncoder().encode(bt)),
                    "A"
            );
            Mono<User> user = userService.createUser(userReq);
            agent.setAgentUserId(Objects.requireNonNull(user.block()).getUserId());
        } else if (StringUtils.equalsIgnoreCase(pMode, "U")) {  // Update
            if ((null != req.getAgentEmail() || null != req.getAgentPass())) {
                Mono<User> user = userService.findUserById(agent.getAgentUserId());
                String usrEmail = (null == req.getAgentEmail()
                        ? Objects.requireNonNull(user.block()).getUserEmail()
                        : req.getAgentEmail());
                String usrPass = (null == req.getAgentPass()
                        ? Objects.requireNonNull(user.block()).getUserPass()
                        : req.getAgentPass());
                byte[] bt = usrPass.getBytes(StandardCharsets.UTF_8);
                userService.updateUser(
                        agent.getAgentUserId(),
                        new UserReq(usrEmail, new String(Base64.getEncoder().encode(bt)), "A")
                );
            }
        }

        if (null != req.getAgentCd())
            agent.setAgentCd(req.getAgentCd());
        if (null != req.getAgentNm())
            agent.setAgentNm(req.getAgentNm());
        if (null != req.getAgentMob())
            agent.setAgentMob(req.getAgentMob());
        if (null != req.getAgentAddr())
            agent.setAgentAddr(req.getAgentAddr());
        if (null != req.getAgentDist())
            agent.setAgentDist(req.getAgentDist());
        if (null != req.getAgentState())
            agent.setAgentState(req.getAgentState());
        if (null != req.getAgentPin())
            agent.setAgentPin(req.getAgentPin());
        if (null != req.getAgentUpi())
            agent.setAgentUpi(req.getAgentUpi());
        if (null != req.getAgentBankName())
            agent.setAgentBankName(req.getAgentBankName());
        if (null != req.getAgentBankAcct())
            agent.setAgentBankAcct(req.getAgentBankAcct());
        if (null != req.getAgentIfscCode())
            agent.setAgentIfscCode(req.getAgentIfscCode());
        if (StringUtils.equals(pMode, "I")) {
            agent.setAgentCreateDate(LocalDateTime.now());
            agent.setAgentApproveFlag(NO_FLAG);
            agent.setAgentDelFlag(NO_FLAG);
        }

        agent.setAgentModOn(LocalDateTime.now());
        repository.save(agent);
    }

    private void setProfileFlags(List<Profile> profiles) {
        profiles.forEach(profile -> {
            profile.setProfileCommissionFlag(
                    StringUtils.equalsIgnoreCase(profile.getProfileCommissionFlag(), "D")
                            ? "Due" : "Paid"
            );
            profile.setProfileApproveFlag(
                    StringUtils.equalsIgnoreCase(profile.getProfileApproveFlag(), "Y")
                            ? "Yes" : "No"
            );
        });
    }

    private void setProfileAttrs(Profile profile, AgentProfileReq req) {
        if (null != req.getProfileNm())
            profile.setProfileNm(req.getProfileNm());
        if (null != req.getProfileMob())
            profile.setProfileMob(req.getProfileMob());
        if (null != req.getProfileDob())
            profile.setProfileDob(req.getProfileDob());
        if (null != req.getProfileGender())
            profile.setProfileGender(req.getProfileGender());
        if (null != req.getProfileEmail())
            profile.setProfileEmail(req.getProfileEmail());
        if (null != req.getProfileResume())
            profile.setProfileResume(req.getProfileResume());
        if (null != req.getProfileAddr())
            profile.setProfileAddr(req.getProfileAddr());
        if (null != req.getProfileDist())
            profile.setProfileDist(req.getProfileDist());
        if (null != req.getProfileState())
            profile.setProfileState(req.getProfileState());
        if (null != req.getProfilePin())
            profile.setProfilePin(req.getProfilePin());
        profile.setProfileCreateDate(LocalDateTime.now());
        profile.setProfileModOn(LocalDateTime.now());
        profile.setProfileApproveFlag(NO_FLAG);
        profile.setProfileCommissionFlag(DUE_FLAG);
        profile.setProfileDelFlag(NO_FLAG);
        profileRepository.save(profile);
    }
}
