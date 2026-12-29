package com.ems.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.ems.entity.EmpEntity;

@Repository
public interface EmpRepository extends JpaRepository<EmpEntity, Long> {

}