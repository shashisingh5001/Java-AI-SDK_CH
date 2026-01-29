package com.sdkintegration.service;

import java.util.List;

import com.sdkintegration.dto.AccessLevelDTO;
import com.sdkintegration.model.dataobject.AccessLevelDO;

public interface AccessLevelService {

	void saveAccesslevel(AccessLevelDTO accessLevelDTO);

	List<AccessLevelDO> getAccessLevels();

}
