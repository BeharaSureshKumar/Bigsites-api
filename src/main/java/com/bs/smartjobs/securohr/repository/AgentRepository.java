package com.bs.smartjobs.securohr.repository;

import com.bs.smartjobs.securohr.model.Agent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AgentRepository extends JpaRepository<Agent, Long> {
    @Query("select a from Agent a where a.agentUserId = :agentUser and a.agentDelFlag = 'N'")
    public Agent findByAgentUser(@Param("agentUser") Long agentUser );
}
