package com.sdkintegration.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.TemplateV10DO;


@Repository
public interface TemplateRepository extends JpaRepository<TemplateV10DO, String>{

	List<TemplateV10DO> findByPinAndSn(String pin, String sn);

	
}
