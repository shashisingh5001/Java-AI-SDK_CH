package com.sdkintegration.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.DeviceOptionDO;


@Repository
public interface DevOptionRepository extends JpaRepository<DeviceOptionDO, String>{

	@Query("Select d from DeviceOptionDO d where d.devId=:devId")
	List<DeviceOptionDO> getDeviceOptionByDeviceId(@Param("devId") String devId);
	
	@Query("Select d.optionValue from DeviceOptionDO d where d.devId=:devId and d.optionName like 'LockCount'")
	String getLockCount(@Param("devId") String devId);

	@Query("Select d.optionValue from DeviceOptionDO d where d.devId=:devId and d.optionName like 'LockCount'")
	int getLockCount1(@Param("devId") String devId);
	
}
