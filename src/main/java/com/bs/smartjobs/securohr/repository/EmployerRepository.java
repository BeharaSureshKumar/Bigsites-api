package com.bs.smartjobs.securohr.repository;

import com.bs.smartjobs.securohr.model.Employer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployerRepository extends JpaRepository<Employer, Long> {
    @Query("select a from Employer a where a.empDeleteFlag = :delFlag")
    public List<Employer> findAllActiveOrInactiveEmployer(@Param("delFlag") String delFlag );
}
