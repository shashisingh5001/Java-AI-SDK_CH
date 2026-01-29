package com.sdkintegration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.AccessLevelDO;

@Repository
public interface AccessLevelRepository extends JpaRepository<AccessLevelDO, String>{

}
