package com.bs.smartjobs.securohr.util;

public final class SQLQueries {
    public static final String AGENTPROFILE_DASHBOARD = """
        SELECT concat('01;', COUNT(*)) as agentProfileCount
        FROM `profile_tab`
        WHERE profile_del_flag = 'N'
        AND profile_agent_id = :agentId
        UNION
        SELECT concat('02;', COUNT(*))
        FROM `profile_tab`
        WHERE profile_del_flag = 'N'
        AND profile_apprv_flag = 'Y'
        AND profile_agent_id = :agentId
        UNION
        SELECT concat('03;', COUNT(*))
        FROM `profile_tab`
        WHERE profile_del_flag = 'N'
        AND profile_apprv_flag = 'N'
        AND profile_agent_id = :agentId
    """;
}
