package com.bs.smartjobs.securohr.repository;

import com.bs.smartjobs.securohr.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {
    @Query("select a from Organization a where a.orgDelFlag = :delFlag")
    public List<Organization> findAllActiveOrInactiveOrganization(@Param("delFlag") String delFlag );
}
