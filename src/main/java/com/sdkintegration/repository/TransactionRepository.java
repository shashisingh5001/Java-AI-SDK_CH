package com.sdkintegration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.TransactionDO;


@Repository
public interface TransactionRepository extends JpaRepository<TransactionDO, String>{

}
