package com.sdkintegration.controller;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sdkintegration.dto.AccessLevelDTO;
import com.sdkintegration.dto.AccessLevelPersonDTO;
import com.sdkintegration.dto.DeviceDTO;
import com.sdkintegration.model.dataobject.CmdmapDO;
import com.sdkintegration.model.dataobject.DeviceDO;
import com.sdkintegration.model.dataobject.RTLogsDO;
import com.sdkintegration.model.dataobject.TimeDO;
import com.sdkintegration.model.dataobject.UserDO;
import com.sdkintegration.repository.DevOptionRepository;
import com.sdkintegration.repository.DeviceRepository;
import com.sdkintegration.repository.RTlogRepository;
import com.sdkintegration.repository.TimeZoneRepository;
import com.sdkintegration.service.AccessLevelPersonService;
import com.sdkintegration.service.AccessLevelService;
import com.sdkintegration.service.CommandService;
import com.sdkintegration.service.DevOptionSevice;
import com.sdkintegration.service.DeviceService;
import com.sdkintegration.service.TimeZoneService;
import com.sdkintegration.service.TransactionService;
import com.sdkintegration.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class UIcontroller {

	@Autowired
	UserService userService;

	@Autowired
	DeviceService deviceService;

	@Autowired
	CommandService commandService;

	@Autowired
	AccessLevelService accessLevelService;

	@Autowired
	RTlogRepository rtlogRepository;

	@Autowired
	TimeZoneService timeZoneService;

	@Autowired
	DevOptionSevice devOptionService;

	@Autowired
	DevOptionRepository devOptionRepository;

	@Autowired
	DeviceRepository deviceRepository;
	
	@Autowired
	TimeZoneRepository timeZoneRepository;
	
	@Autowired
	AccessLevelPersonService accessLevelPersonService;
	
	@Autowired
	TransactionService transactionService;

	@GetMapping("/")
	public String home() {
		
		return "index";
	}
	
	@GetMapping("/index")
	public String viewHomePage(ModelMap model) {
		List<UserDO> userlist = userService.getAllusers();
		model.addAttribute("userlist", userlist);
		return "index";
	}

	@GetMapping("/showNewUserForm")
	public String showNewUserForm(ModelMap model) {
		UserDO user = new UserDO();
		model.addAttribute("user", user);
		return "SaveUser";
	}

	@PostMapping("/saveUser")
	public String saveUser(@ModelAttribute("user") UserDO user) {
		userService.saveUser(user);
		return "redirect:/index";
	}

	@GetMapping("/deleteUser/{id}")
	public String deleteUser(@PathVariable(value = "id") String id) {

		this.userService.deleteUserById(id);
		return "redirect:/index";
	}

	@GetMapping("/getDevice")
	public String getDevices(ModelMap model) {
		List<DeviceDO> devicelist = deviceService.getAlldevices();
		model.addAttribute("devicelist", devicelist);

		return "Devices.html";

	}

	@GetMapping("/deviceCmd")
	public String devicecmd(ModelMap model) {
		model.addAttribute("devices", deviceService.getAlldevices());
		model.addAttribute("cmdList", commandService.getAllCmd());
		model.addAttribute("transactionList", transactionService.getAllTransaction());
		return "DeviceCommand.html";

	}

	@PostMapping("/saveCmd")
	public void saveCommand(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		commandService.doPost(request, response);
	}

	@GetMapping("/getreturn/{Id}")
	public CmdmapDO getCommadreturnValue(@PathVariable Long Id) {
		return commandService.findById(Id);

	}

	// ---------Time Zones-------
	@GetMapping("/TimeZone")
	public String SynkTimezone(ModelMap model) {
	
		return "TimeZone";
	}

	// ---------Access Levels-------
	@GetMapping("/AccessLevel")
	public String accesslevels(ModelMap model) {
		model.addAttribute("accessList", accessLevelService.getAccessLevels());
		model.addAttribute("userlist", userService.getAllusers());

		List<DeviceDTO> devListDto = new ArrayList<>();

		List<DeviceDO> device = deviceRepository.findAll();
		device.forEach(dev -> {
			String lockCount = devOptionRepository.getLockCount(dev.getId());
			DeviceDTO devDto = new DeviceDTO();
			devDto.setDeviceSn(dev.getDeviceSn());
			devDto.setLockCount(lockCount);
			devListDto.add(devDto);
		});
		model.addAttribute("doorList", devListDto);

		StringBuilder str = new StringBuilder();
		for (DeviceDTO d : devListDto) {
			str.append("<tr>").append("<td>").append(d.getDeviceSn()).append("</td>");
			try {
			int lock = Integer.parseInt(d.getLockCount());
			
			for (int i = 1; i <= lock; i++) {
				str.append("<td><input type='checkbox' id='").append(d.getDeviceSn()+"_Door"+i).append("'> Door ").append(i + "").append("</td>");
			}
			}catch(Exception e)
			{
				e.printStackTrace();
			}
			str.append("</tr>");
		}

		model.addAttribute("doors",str.toString());
		
		//--------To fetch 24hours time zone in UI-----------
		List<TimeDO> realTime = timeZoneRepository.findAll();
		model.addAttribute("realTime", realTime);
		
		return "AccessLevel";
	}

	// ----save access levels---
	@PostMapping("/saveAccessLevel")
	public String saveAccessLevel(@ModelAttribute("accessLevelDTO") AccessLevelDTO accessLevelDTO) {
				
		accessLevelService.saveAccesslevel(accessLevelDTO);
		return "AccessLevel";

	}

	// -------------get RealTime logs-----------
	@GetMapping("/rtloglist")
	public String rtLogList(ModelMap model) {
		List<RTLogsDO> rtlogslist = rtlogRepository.findAll();
		model.addAttribute("rtlogslist", rtlogslist);
		return "Monitoring";
	}

	// -------------Time Zone-----------
	@PostMapping("/timeZone")
	public String saveTimeZone(@ModelAttribute("timedo") TimeDO timedo) {
		timeZoneService.saveTimeZone(timedo);
		return "redirect:/timeZone";
	}
	// -------------AccessLevel Person-----------
	@PostMapping("/accessLevelPer")
	public void AccessLevelPerson(@ModelAttribute("accessLevelPersonDTO") AccessLevelPersonDTO accessLevelPersonDTO)
	{
	 accessLevelPersonService.saveAccessLevelPerson(accessLevelPersonDTO);
	}

}
