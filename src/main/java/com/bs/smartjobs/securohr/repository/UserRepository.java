package com.bs.smartjobs.securohr.repository;

import com.bs.smartjobs.securohr.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Query("select a from User a where a.userDelFlag = :delFlag")
    public List<User> findAllActiveOrInactiveUser(@Param("delFlag") String delFlag );

    @Query("select a from User a where a.userEmail = :email")
    public User findUserByEmail(@Param("email") String email );

    @Query("select a from User a where a.userEmail = :email and a.userDelFlag = 'N'")
    public User findActiveUserByEmail(@Param("email") String email );

    @Query(value = "SELECT * FROM user_tab WHERE user_password IN :address", nativeQuery = true)
    public List<User> findListUser(@Param("address") List<String> address );

    @Query(value = "SELECT * FROM user_tab WHERE user_id = :userId AND user_type = :userType AND user_delete_flag = 'N'", nativeQuery = true)
    public Optional<User> findUserByIdAndType(@Param("userId") Long userId, @Param("userType") String userType);
}
