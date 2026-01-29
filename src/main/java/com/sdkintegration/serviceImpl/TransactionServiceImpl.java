package com.sdkintegration.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sdkintegration.model.dataobject.TransactionDO;
import com.sdkintegration.repository.TransactionRepository;
import com.sdkintegration.service.TransactionService;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService{

	@Autowired
	TransactionRepository transactionRepository;
	
	@Override
	public List<TransactionDO> getAllTransaction() {
		
		return transactionRepository.findAll();
	}

}
