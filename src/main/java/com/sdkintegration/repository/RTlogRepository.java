package com.sdkintegration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.RTLogsDO;

@Repository
public interface RTlogRepository extends JpaRepository<RTLogsDO, String>{

	
}
