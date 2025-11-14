package com.bs.smartjobs.securohr.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
@Entity
@Table(name = "oppurtunity_select_tab")
public class OpportunitySelection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "oppurtunity_select_id")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "oppurtunity_select_oppurtunity_id", referencedColumnName = "oppurtunity_id")
    private Opportunity oppurtunityId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "oppurtunity_select_profile_id", referencedColumnName = "profile_id")
    private Profile profileId;

    @Column(name = "oppurtunity_select_create_date", nullable = false)
    private LocalDate opportunitySelectionCreateDate;
}