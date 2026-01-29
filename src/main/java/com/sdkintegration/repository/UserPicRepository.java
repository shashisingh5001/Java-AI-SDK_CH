package com.sdkintegration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.UserPicDO;


@Repository
public interface UserPicRepository extends JpaRepository<UserPicDO, String>{
	
	UserPicDO findByPinAndSn(String Pin, String Sn);
}
