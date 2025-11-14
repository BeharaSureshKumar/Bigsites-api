package com.bs.smartjobs.securohr.repository;

import com.bs.smartjobs.securohr.model.JobDescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JobDescriptionRepository extends JpaRepository<JobDescription, Long> {
    @Query("select a from JobDescription a where a.empJdelFlag = :delFlag")
    public List<JobDescription> findAllActiveOrInactiveJdRecs(@Param("delFlag") String delFlag );

    @Query("select a from JobDescription a where a.empId = :empId and a.empJdelFlag = 'N'")
    public List<JobDescription> findAllActiveJdRecsByEmp(@Param("empId") Long empId );
}
