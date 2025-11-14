package com.bs.smartjobs.securohr.repository;

import com.bs.smartjobs.securohr.model.JobSeeker;
import com.bs.smartjobs.securohr.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobSeekerRepository extends JpaRepository<Profile, Long> {
    @Query("select a from JobSeeker a where a.jsDelFlag = :delFlag")
    public List<Profile> findAllActiveOrInactiveJobSeeker(@Param("delFlag") String delFlag );

    @Query("select a from Profile a where a.profileUserId = :jobSeekerUserId and a.profileDelFlag = 'N'")
    public Profile findByProfileUser(@Param("jobSeekerUserId") Long jobSeekerUserId );

}
