package com.bs.smartjobs.securohr.service.impl;

import com.bs.smartjobs.securohr.exception.BadRequestException;
import com.bs.smartjobs.securohr.mapper.ProfileMapper;
import com.bs.smartjobs.securohr.dto.ProfileReq;
import com.bs.smartjobs.securohr.exception.NotFoundException;
import com.bs.smartjobs.securohr.model.Profile;
import com.bs.smartjobs.securohr.model.User;
import com.bs.smartjobs.securohr.repository.JobSeekerRepository;
import com.bs.smartjobs.securohr.repository.ProfileRepository;
import com.bs.smartjobs.securohr.repository.UserRepository;
import com.bs.smartjobs.securohr.service.JobSeekerService;
import com.bs.smartjobs.securohr.service.UserService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
public class JobSeekerServiceImpl implements JobSeekerService {

    private final JobSeekerRepository repository;
    private final ProfileMapper profileMapper;
    private static final int PROFILE_CODE_SUFFIX_WIDTH = 5;

    @Autowired
    private UserService userService;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    public JobSeekerServiceImpl(JobSeekerRepository repository, ProfileMapper profileMapper) {
        this.repository = repository;
        this.profileMapper = profileMapper;
    }


    @Override
    public Flux<Profile> getJobSeekers() {
        log.info("JobSeekerServiceImpl:: getJobSeekers");
        return Flux.fromIterable(repository.findAll());
    }

    @Override
    public Flux<Profile> findAllActiveJobSeeker() {
        log.info("JobSeekerServiceImpl:: findAllActiveJobSeeker");
        return Flux.fromIterable(repository.findAllActiveOrInactiveJobSeeker("N"));
    }

    @Override
    public Flux<Profile> findAllInactiveJobSeeker() {
        log.info("JobSeekerServiceImpl:: findAllInactiveJobSeeker");
        return Flux.fromIterable(repository.findAllActiveOrInactiveJobSeeker("Y"));
    }

    @Override
    public Mono<Profile> findById(Long id) {
        log.info("JobSeekerServiceImpl:: findById({})", id);
        return Mono.justOrEmpty(repository.findById(id)).
                switchIfEmpty(Mono.error(new NotFoundException("Profile not found with id: " + id)));
    }

    @Transactional
    @Override
    public Mono<Profile> createJobSeeker(ProfileReq req) {
        log.info("JobSeekerServiceImpl:: createJobSeeker");

        // Validate that profileUserId is provided
        if (req == null || req.getProfileUserId() <= 0) {
            log.error("JobSeekerServiceImpl:: createJobSeeker - profileUserId is required");
            return Mono.error(new IllegalArgumentException("profileUserId is required"));
        }

        log.info("JobSeekerServiceImpl:: createJobSeeker - Validating user with id: {}", req.getProfileUserId());

        // Step 1: Validate user exists, is active, and has userType = 'J' in a single query
        Optional<User> userOpt = userRepository.findUserByIdAndType(req.getProfileUserId(), "J");
        if (userOpt.isEmpty()) {
            log.error("JobSeekerServiceImpl:: createJobSeeker - Job Seeker not found with id: {}", req.getProfileUserId());
            return Mono.error(new NotFoundException("Job Seeker not found or user is not of type J"));
        }

        User user = userOpt.get();
        log.info("JobSeekerServiceImpl:: createJobSeeker - User validated successfully: {}", user.getUserId());

        // Step 2: Generate profile code
        String generatedCode = generateNextProfileCodeSync();
        log.info("JobSeekerServiceImpl:: createJobSeeker - Generated profile code: {}", generatedCode);

        // Step 3: Map request to Profile entity
        Profile profile = profileMapper.profileReqToProfile(req);

        // Step 4: Set critical fields
        profile.setProfileCd(generatedCode);
        profile.setProfileUserId(req.getProfileUserId());

        log.info("JobSeekerServiceImpl:: createJobSeeker - Profile prepared for save - Code: {}, UserId: {}",
                profile.getProfileCd(), profile.getProfileUserId());

        // Step 5: Save to database
        log.info("JobSeekerServiceImpl:: createJobSeeker - Saving profile to database");
        Profile savedProfile = repository.save(profile);
        log.info("JobSeekerServiceImpl:: createJobSeeker - Profile saved successfully with id: {}, code: {}",
                savedProfile.getProfileId(), savedProfile.getProfileCd());

        return Mono.just(savedProfile);
    }

    @Override
    public Mono<Profile> updateJobSeeker(Long id, ProfileReq req) {
        log.info("JobSeekerServiceImpl:: updateJobSeeker({})", id);
        Profile profileObj = null;
        Optional<Profile> jobSeekerOpt = repository.findById(id);
        if (jobSeekerOpt.isPresent() ) {
            if (jobSeekerOpt.get().getProfileApproveFlag().equalsIgnoreCase("N")) {
                profileObj = jobSeekerOpt.get();
                profileMapper.updateProfileFromReq(req, profileObj);
                profileObj.setProfileModOn(LocalDateTime.now());
                repository.save(profileObj);
                return Mono.just(profileObj);
            } else {
    throw new BadRequestException("Profile has already been approved; Cannot modify");
            }
        } else {
            throw  new NotFoundException(" No data found with id : "+id);

        }

    }

    @Override
    public Mono<Profile> deleteJobSeeker(Long id, String delFlag) {
        log.info("JobSeekerServiceImpl:: deleteJobSeeker({})", id);
        Profile js = null;
        Optional<Profile> jsOpt = repository.findById(id);
        if (jsOpt.isPresent()) {
            js = jsOpt.get();
            js.setProfileDelFlag(delFlag);
            js.setProfileModOn(LocalDateTime.now());
            repository.save(js);
        }
        return Mono.justOrEmpty(js);
    }


    @Override
    public Mono<Profile> getByUserId(Long userId) {
        log.info("JobSeekerServiceImpl:: getByUserId({})", userId);
        return Mono.justOrEmpty(repository.findByProfileUser(userId));
    }

    /**
     * Generates the next profile code in sequence (e.g., JS00001, JS00002, etc.)
     */
    private String generateNextProfileCodeSync() {
        log.info("JobSeekerServiceImpl:: generateNextProfileCodeSync - Generating next profile code");

        String prefix = "JS"; // Can be moved to application.yaml if needed

        Optional<Profile> lastProfile = profileRepository.findTopByOrderByProfileIdDesc();

        int nextNumber = 1;
        if (lastProfile.isPresent() && lastProfile.get().getProfileCd() != null) {
            String lastCode = lastProfile.get().getProfileCd();
            int lastNumber = extractNumericSuffix(lastCode);
            nextNumber = lastNumber + 1;
        }

        String generatedCode = String.format("%s%0" + PROFILE_CODE_SUFFIX_WIDTH + "d", prefix, nextNumber);
        log.info("JobSeekerServiceImpl:: generateNextProfileCodeSync - Generated code: {}", generatedCode);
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
            log.warn("JobSeekerServiceImpl:: extractNumericSuffix - Failed to parse numeric suffix from code: {}", code);
            return 0;
        }
    }

}
