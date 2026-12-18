package com.company.pritomatic.rmc.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.company.pritomatic.rmc.entity.Users;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {

    @Query("SELECT u.role FROM Users u WHERE u.uid = :uid")
    Optional<String> findRoleByUid(@Param("uid") Long uid);

    @Query("SELECT u.role FROM Users u WHERE u.username = :username")
    Optional<String> findRoleByUsername(@Param("username") String username);

    @Query("SELECT u FROM Users u WHERE u.username = :identifier OR u.email = :identifier")
    Optional<Users> findByUsernameOrEmail(@Param("identifier") String identifier);

    boolean existsByEmailAndUidNot(String email, Long uid);
}
