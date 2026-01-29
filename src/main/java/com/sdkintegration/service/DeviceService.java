package com.sdkintegration.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sdkintegration.model.dataobject.DeviceDO;
import com.sdkintegration.util.Result;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface DeviceService {

	Result createDevices(DeviceDO deviceDO);

	String registryDevice(HttpServletRequest request) throws IOException;

	void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException;

	List<DeviceDO> getAlldevices();

	List<String> getAllDeviceSn();

	List<String> getSN();

}
