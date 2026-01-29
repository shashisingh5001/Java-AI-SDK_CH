package com.sdkintegration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.BioPhotoDO;

public interface BioPhotoRepository extends JpaRepository<BioPhotoDO, String>{

BioPhotoDO	findByPinAndSn(String pin, String sn);

}
