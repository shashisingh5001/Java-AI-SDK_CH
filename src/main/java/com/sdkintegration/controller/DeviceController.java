package com.sdkintegration.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sdkintegration.model.dataobject.DeviceDO;
import com.sdkintegration.service.DeviceService;
import com.sdkintegration.util.Result;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/")

public class DeviceController {

	@Autowired
	public DeviceService deviceService;

	@PostMapping("devices")
	public Result createDevice(@RequestBody DeviceDO deviceDO) {

		return deviceService.createDevices(deviceDO);
	}

	@PostMapping("iclock/*")
	public void registry1(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		deviceService.doPost(request, response);
	}

	@GetMapping("iclock/*")
	public void registry(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		deviceService.doPost(request, response);
	}

}
