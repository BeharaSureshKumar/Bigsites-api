package com.bs.smartjobs.securohr.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name="`user_tab`")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "user_email_address", length = 100)
    private String userEmail;

    @Column(name = "user_password", length = 255)
    private String userPass;

    @Column(name = "user_type", length = 1)
    private String userType;

    @Column(name = "user_datetime")
    private LocalDateTime userModOn;

    @Column(name = "user_delete_flag", length = 1)
    private String userDelFlag;
}
