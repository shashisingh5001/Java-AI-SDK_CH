package com.sdkintegration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.UserDO;

@Repository
public interface UserRepository extends JpaRepository<UserDO, String>{

	UserDO findAllById(String s);

	//UserDO findAllById(String userId);
	
	UserDO findByPinAndSn(String pin,String sn);



}
