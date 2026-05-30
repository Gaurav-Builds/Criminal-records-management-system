package com.criminalmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.criminalmanagement.entity.FirEntity;

@Repository
public interface FirRepository extends JpaRepository<FirEntity, String> {
}
