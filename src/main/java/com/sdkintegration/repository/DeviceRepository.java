package com.sdkintegration.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.DeviceDO;


@Repository
public interface DeviceRepository extends JpaRepository<DeviceDO, String> {

	void save(ArrayList list);

	@Query("Select d from DeviceDO d where d.deviceSn=:sn")
	DeviceDO findBySn(@Param("sn") String sn);

	@Query("Select d.deviceSn from DeviceDO d")
	List<String> getAllDeviceSn();
	
	
	@Query("Select d from DeviceDO d where d.id=:id")
	List<DeviceDO> getDeviceByDeviceId(@Param("id") String id);

	// void save(String devicedetail);
	// void save(Object obj);

}
