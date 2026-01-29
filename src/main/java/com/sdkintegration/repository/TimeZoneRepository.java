package com.sdkintegration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.TimeDO;


@Repository
public interface TimeZoneRepository extends JpaRepository<TimeDO, Integer>{

	//TimeDO findById(String string);

	TimeDO findByTimeSegid(Integer integer);

}
