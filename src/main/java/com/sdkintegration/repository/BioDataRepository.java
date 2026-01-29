package com.sdkintegration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.BioDataDO;

@Repository
public interface BioDataRepository extends JpaRepository<BioDataDO, String>{

	BioDataDO findByPinAndSn(String pin, String sn);

}
