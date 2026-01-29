package com.sdkintegration.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sdkintegration.model.dataobject.AccessLevelPersonDO;

public interface AccessLevelPersonRepository extends JpaRepository<AccessLevelPersonDO, String>{

}
