package com.bs.smartjobs.securohr.service.impl;

import com.bs.smartjobs.securohr.dto.AgentProfileReq;
import com.bs.smartjobs.securohr.dto.ProfileReq;
import com.bs.smartjobs.securohr.dto.UserReq;
import com.bs.smartjobs.securohr.model.Profile;
import com.bs.smartjobs.securohr.model.User;
import com.bs.smartjobs.securohr.repository.ProfileRepository;
import com.bs.smartjobs.securohr.repository.UserRepository;
import com.bs.smartjobs.securohr.service.ProfileService;
import com.bs.smartjobs.securohr.service.UserService;
import com.bs.smartjobs.securohr.mapper.ProfileMapper;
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

import static com.bs.smartjobs.securohr.util.AppConstants.NO_FLAG;

@Service
@Slf4j
public class ProfileServiceImpl implements ProfileService {
    @Autowired
    private ProfileRepository repository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private ProfileMapper profileMapper;

    private static final int PROFILE_CODE_SUFFIX_WIDTH = 5;

    @Override
    public Flux<Profile> getProfiles() {
        log.info("ProfileServiceImpl:: getProfiles");
        return Flux.fromIterable(repository.findAll());
    }

    @Override
    public Mono<Profile> getById(Long id) {
        log.info("ProfileServiceImpl:: getById({})", id);
        return Mono.justOrEmpty(repository.findById(id));
    }

    @Override
    public Mono<Profile> getByUserId(Long userId) {
        log.info("ProfileServiceImpl:: getByUserId({})", userId);
        return Mono.justOrEmpty(repository.findByProfileUser(userId));
    }

    @Transactional
    @Override
    public Mono<Profile> createProfile(ProfileReq req) {
        log.info("ProfileServiceImpl:: createProfile");

        // Validate that profileUserId is provided
        if (req == null || req.getProfileUserId() <= 0) {
            log.error("ProfileServiceImpl:: createProfile - profileUserId is required");
            return Mono.error(new IllegalArgumentException("profileUserId is required"));
        }

        log.info("ProfileServiceImpl:: createProfile - Validating user with id: {}", req.getProfileUserId());

        // Step 1: Validate user exists, is active, and has userType = 'J' in a single query
        Optional<User> userOpt = userRepository.findUserByIdAndType(req.getProfileUserId(), "J");
        if (userOpt.isEmpty()) {
            log.error("ProfileServiceImpl:: createProfile - Job Seeker not found with id: {}", req.getProfileUserId());
            return Mono.error(new NotFoundException("Job Seeker not found or user is not of type J"));
        }

        User user = userOpt.get();
        log.info("ProfileServiceImpl:: createProfile - User validated successfully: {}", user.getUserId());

        // Step 2: Generate profile code
        String generatedCode = generateNextProfileCodeSync();
        log.info("ProfileServiceImpl:: createProfile - Generated profile code: {}", generatedCode);

        // Step 3: Map request to Profile entity
        Profile profile = profileMapper.profileReqToProfile(req);

        // Step 4: Set critical fields
        profile.setProfileCd(generatedCode);
        profile.setProfileUserId(req.getProfileUserId());

        log.info("ProfileServiceImpl:: createProfile - Profile prepared for save - Code: {}, UserId: {}",
                profile.getProfileCd(), profile.getProfileUserId());

        // Step 5: Save to database
        log.info("ProfileServiceImpl:: createProfile - Saving profile to database");
        Profile savedProfile = repository.save(profile);
        log.info("ProfileServiceImpl:: createProfile - Profile saved successfully with id: {}, code: {}",
                savedProfile.getProfileId(), savedProfile.getProfileCd());

        return Mono.just(savedProfile);
    }

    /**
     * Generates the next profile code in sequence (e.g., JS00001, JS00002, etc.)
     */
    private String generateNextProfileCodeSync() {
        log.info("ProfileServiceImpl:: generateNextProfileCodeSync - Generating next profile code");

        String prefix = "JS"; // Can be moved to application.yaml if needed

        Optional<Profile> lastProfile = repository.findTopByOrderByProfileIdDesc();

        int nextNumber = 1;
        if (lastProfile.isPresent() && lastProfile.get().getProfileCd() != null) {
            String lastCode = lastProfile.get().getProfileCd();
            int lastNumber = extractNumericSuffix(lastCode);
            nextNumber = lastNumber + 1;
        }

        String generatedCode = String.format("%s%0" + PROFILE_CODE_SUFFIX_WIDTH + "d", prefix, nextNumber);
        log.info("ProfileServiceImpl:: generateNextProfileCodeSync - Generated code: {}", generatedCode);
        return generatedCode;
    }

    /**
     * Extracts numeric suffix from profile code
     */
    private int extractNumericSuffix(String code) {
        if (code == null) return 0;
        String digits = code.replaceAll("^.*?(\\d+)$", "$1");
        try {
            return Integer.parseInt(digits);
        } catch (NumberFormatException e) {
            log.warn("ProfileServiceImpl:: extractNumericSuffix - Failed to parse numeric suffix from code: {}", code);
            return 0;
        }
    }

    @Override
    public Mono<Profile> updateProfile(Long id, ProfileReq req) {
        log.info("ProfileServiceImpl:: updateProfile({})", id);
        Profile profile = null;
        Optional<Profile> profileOpt = repository.findById(id);
        if (profileOpt.isPresent()) {
            profile = profileOpt.get();
          //  setProfile(profile, req, "U");
        }
        return Mono.justOrEmpty(profile);
    }

    @Override
    public Mono<Profile> deleteProfile(Long id, String deleteFlag) {
        log.info("ProfileServiceImpl:: deleteProfile({})", id);
        Profile profile = null;
        Optional<Profile> profileOpt = repository.findById(id);
        if (profileOpt.isPresent()) {
            profile = profileOpt.get();
            profile.setProfileDelFlag(deleteFlag);
            profile.setProfileModOn(LocalDateTime.now());
            repository.save(profile);
        }
        return Mono.justOrEmpty(profile);
    }

    @Override
    public Mono<Profile> updateAgentProfile(Long id, AgentProfileReq req) {
        log.info("ProfileServiceImpl:: updateAgentProfile({})", id);
        Profile profile = null;
        Optional<Profile> profileOpt = repository.findById(id);
        if (profileOpt.isPresent()) {
            profile = profileOpt.get();
            profile.setProfileModOn(LocalDateTime.now());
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
            repository.save(profile);
        }

        return Mono.justOrEmpty(profile);
    }

   /* @Transactional
    public void setProfile(Profile profile, ProfileReq req, String pMode) {
        if (StringUtils.equalsIgnoreCase(pMode, "I")) { // Create
            byte[] bt = req.getProfilePass().getBytes(StandardCharsets.UTF_8);

            UserReq userReq = new UserReq(
                    req.getProfileEmail(),
                    new String(Base64.getEncoder().encode(bt)),
                    "P"
            );
            Mono<User> user = userService.createUser(userReq);
            profile.setProfileUserId(Objects.requireNonNull(user.block()).getUserId());
        } else if (StringUtils.equalsIgnoreCase(pMode, "U")) {  // Update
            if ((null != req.getProfileEmail() || null != req.getProfilePass())) {
                Mono<User> user = userService.findUserById(profile.getProfileUserId());
                String usrEmail = (null == req.getProfileEmail()
                        ? Objects.requireNonNull(user.block()).getUserEmail()
                        : req.getProfileEmail());
                String usrPass = (null == req.getProfilePass()
                        ? Objects.requireNonNull(user.block()).getUserPass()
                        : req.getProfilePass());
                byte[] bt = usrPass.getBytes(StandardCharsets.UTF_8);
                userService.updateUser(
                        profile.getProfileUserId(),
                        new UserReq(usrEmail, new String(Base64.getEncoder().encode(bt)), "P")
                );
            }
        }

        if (null != req.getProfileNm())
            profile.setProfileNm(req.getProfileNm());
        if (null != req.getProfileMob())
            profile.setProfileMob(req.getProfileMob());
        if (null != req.getProfileDob())
            profile.setProfileDob(req.getProfileDob());
        if (null != req.getProfileGender())
            profile.setProfileGender(req.getProfileGender());
        if (null != req.getProfileEdu())
            profile.setProfileEdu(req.getProfileEdu());
        if (null != req.getProfileExp())
            profile.setProfileExp(req.getProfileExp());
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
        if (StringUtils.equals(pMode, "I")) {
            profile.setProfileCreateDate(LocalDateTime.now());
            profile.setProfileApproveFlag(NO_FLAG);
            profile.setProfileDelFlag(NO_FLAG);
        }

        profile.setProfileModOn(LocalDateTime.now());
        repository.save(profile);
    }*/
}
