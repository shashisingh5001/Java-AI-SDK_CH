package com.sdkintegration.service;

import java.io.IOException;
import java.util.List;

import com.sdkintegration.model.dataobject.CmdmapDO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface CommandService {

	// void saveUser(CmdmapDTO cmddto);

	void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException;

	CmdmapDO findById(Long Id);

	List<CmdmapDO> getAllCmd();

}
