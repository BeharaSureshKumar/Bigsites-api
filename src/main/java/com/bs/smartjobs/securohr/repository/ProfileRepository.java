package com.bs.smartjobs.securohr.repository;

import com.bs.smartjobs.securohr.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

import static com.bs.smartjobs.securohr.util.SQLQueries.AGENTPROFILE_DASHBOARD;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    @Query(value = AGENTPROFILE_DASHBOARD, nativeQuery = true)
    public List<String> getProfileCountsCreatedByAgent(@Param("agentId") Long agentId );

    @Query("select a from Profile a where a.profileUserId = :profileUser and a.profileDelFlag = 'N'")
    public Profile findByProfileUser(@Param("profileUser") Long profileUser );

    @Query("select a from Profile a where a.profileAgentId = :agentId and a.profileDelFlag = 'N'")
    public List<Profile> getAllProfilesCreatedByAgent(@Param("agentId") Long agentId );

    @Query("select a from Profile a where a.profileAgentId = :agentId and a.profileEmail = :profilemail and a.profileDelFlag = 'N'")
    public Optional<Profile> getProfileByEmailCreatedByAgent(
            @Param("agentId") Long agentId,
            @Param("profilemail") String profilemail
    );

    @Query("select a from Profile a where a.profileAgentId = :agentId and a.profileApproveFlag = :auflag and a.profileDelFlag = 'N'")
    public List<Profile> getAUProfilesCreatedByAgent(
            @Param("agentId") Long agentId,
            @Param("auflag") String auflag
    );

    @Query("select a from Profile a where a.profileAgentId = :agentId and a.profileCommissionFlag = 'D' and a.profileDelFlag = 'N'")
    public List<Profile> getProfilesCommissionDue(@Param("agentId") Long agentId );

    @Query("select a from Profile a order by a.profileId desc limit 1")
    public Optional<Profile> findTopByOrderByProfileIdDesc();
}
