package com.vipl.elabmigrate.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vipl.elabmigrate.entity.UserMaster;



public interface UserMasterRepository extends JpaRepository<UserMaster, Integer> {

    Optional<UserMaster> findByTusername(String tusername);
}
