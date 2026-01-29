package com.sdkintegration.serviceImpl;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sdkintegration.dto.AccessLevelDTO;
import com.sdkintegration.model.dataobject.AccessLevelDO;
import com.sdkintegration.model.dataobject.CmdmapDO;
import com.sdkintegration.model.dataobject.DeviceDO;
import com.sdkintegration.model.dataobject.TimeDO;
import com.sdkintegration.repository.AccessLevelRepository;
import com.sdkintegration.repository.CommandRepository;
import com.sdkintegration.repository.DeviceRepository;
import com.sdkintegration.repository.TimeZoneRepository;
import com.sdkintegration.service.AccessLevelService;


@Service
@Transactional
public class AccesslevelServiceImpl implements AccessLevelService{
	
	@Autowired
	AccessLevelRepository accessLevelRepository;

	@Autowired
	CommandRepository commandRepository;

	@Autowired
	DeviceRepository deviceRepository;

	@Autowired
	TimeZoneRepository timeZoneRepository;

	CmdmapDO cmdmapdo=new CmdmapDO();
	@Override
	public void saveAccesslevel(AccessLevelDTO accessLevelDTO) {
		
		AccessLevelDO accessLevel=new AccessLevelDO();
		accessLevel.setAccesslevel(accessLevelDTO.getAccesslevel());
		accessLevel.setCode(accessLevelDTO.getCode());
		
		for(String s : accessLevelDTO.getDoorId().split(",")) {
			if(!s.equals("")) {
				accessLevel.setDoorId(s);
			}
		}
		accessLevel.setTimeSegid(accessLevelDTO.getTimeSegid());
		accessLevel.setTiomeZone(accessLevelDTO.getTiomeZone());
		
		for(String s : accessLevelDTO.getDoorId().split(",")) {
			if(!s.equals("")) {
				accessLevel.setSn(s.split("_")[0]);
			}
		}
		accessLevelRepository.save(accessLevel);

		//---------------saving command in command table-------

		System.out.println("here are we ");
		System.out.println(accessLevel);
		
		TimeDO time= timeZoneRepository.findByTimeSegid(accessLevelDTO.getTimeSegid());
		String	cmd = "DATA UPDATE timezone TimezoneId="+time.getTimeSegid().toString()+"\tSunTime1="+time.getSunstart1().replace(":", "")+"\tSunTime2="+time.getSunstart2().replace(":", "")+"\tSunTime3="+time.getSunstart3().replace(":", "")+"\tMonTime1="+time.getMonstart1().replace(":", "")+"\tMonTime2="+time.getMonstart2().replace(":", "")+"\tMonTime3="+time.getMonstart3().replace(":", "")+"\tTueTime1="+time.getTuestart1().replace(":", "")+"\tTueTime2="+time.getTuestart2().replace(":", "")+"\tTueTime3="+time.getTuestart3().replace(":", "")+"\tWedTime1="+time.getWedstart1().replace(":", "")+"\tWedTime2="+time.getWedstart2().replace(":", "")+"\tWedTime3="+time.getWedstart3().replace(":", "")+"\tThuTime1="+time.getThustart1().replace(":", "")+"\tThuTime2="+time.getThustart2().replace(":", "")+"\tThuTime3="+time.getThustart3().replace(":", "")+"\tFriTime1="+time.getFristart1().replace(":", "")+"\tFriTime2="+time.getFristart2().replace(":", "")+"\tFriTime3="+time.getFristart3().replace(":", "")+"\tSatTime1="+time.getSatstart1().replace(":", "")+"\tSatTime2="+time.getSatstart2().replace(":", "")+"\tSatTime3="+time.getSatstart3().replace(":", "")+"\tHol1Time1="+time.getHol1start1().replace(":", "")+"\tHol1Time2="+time.getHol1start2().replace(":", "")+"\tHol1Time3="+time.getHol1start3().replace(":", "")+"\tHol2Time1="+time.getHol2start1().replace(":", "")+"\tHol2Time2="+time.getHol2start2().replace(":", "")+"\tHol2Time3="+time.getHol2start3().replace(":", "")+"\tHol3Time1="+time.getHol3start1().replace(":", "")+"\tHol3Time2="+time.getHol3start2().replace(":", "")+"\tHol3Time3="+time.getHol3start3().replace(":", "")+"";
		
		for(String s : accessLevelDTO.getDoorId().split(",")) {
			if(!s.equals("")) {
				DeviceDO devicesn = deviceRepository.findBySn(s.split("_")[0]);

				if (cmd != null && cmd.length() > 0) {
					System.out.println("hey it's me command 2");
					System.out.println(cmd);
					cmdmapdo.setSn(devicesn.getDeviceSn());
					cmdmapdo.setDeviID(devicesn.getId());
					cmdmapdo.setCmd(cmd);
					commandRepository.save(cmdmapdo);
				}	
			}

		}
	}
	@Override
	public List<AccessLevelDO> getAccessLevels() {
		return accessLevelRepository.findAll();		 
	}



}
