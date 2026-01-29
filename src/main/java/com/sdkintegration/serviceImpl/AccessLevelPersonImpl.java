package com.sdkintegration.serviceImpl;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.sdkintegration.dto.AccessLevelPersonDTO;
import com.sdkintegration.model.dataobject.AccessLevelDO;
import com.sdkintegration.model.dataobject.AccessLevelPersonDO;
import com.sdkintegration.model.dataobject.BioDataDO;
import com.sdkintegration.model.dataobject.BioPhotoDO;
import com.sdkintegration.model.dataobject.CmdmapDO;
import com.sdkintegration.model.dataobject.DeviceDO;
import com.sdkintegration.model.dataobject.TemplateV10DO;
import com.sdkintegration.model.dataobject.UserDO;
import com.sdkintegration.model.dataobject.UserPicDO;
import com.sdkintegration.repository.AccessLevelPersonRepository;
import com.sdkintegration.repository.AccessLevelRepository;
import com.sdkintegration.repository.BioDataRepository;
import com.sdkintegration.repository.BioPhotoRepository;
import com.sdkintegration.repository.CommandRepository;
import com.sdkintegration.repository.DeviceRepository;
import com.sdkintegration.repository.TemplateRepository;
import com.sdkintegration.repository.UserPicRepository;
import com.sdkintegration.repository.UserRepository;
import com.sdkintegration.service.AccessLevelPersonService;


@Repository
public class AccessLevelPersonImpl implements AccessLevelPersonService
{
	@Autowired
	AccessLevelPersonRepository accessLevelPersonRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	AccessLevelRepository accessLevelRepository;
	
	@Autowired
	DeviceRepository deviceRepository;
	
	@Autowired
	CommandRepository commmandRepository;
	
	@Autowired
	BioDataRepository bioDataRepository;
	
	@Autowired
	BioPhotoRepository bioPhotoRepository;
	
	@Autowired
	UserPicRepository userPicRepository;
	
	@Autowired
	TemplateRepository templateRepository;
	
	@Override
	public void saveAccessLevelPerson(AccessLevelPersonDTO accessLevelPersonDTO) 
	{
		
		List<AccessLevelPersonDO> access=new ArrayList<>();
		List<CmdmapDO> cmdList=new ArrayList<>();
		for(String s : accessLevelPersonDTO.getUserDO().split(",")) {
			if(!s.equals("")) {
				AccessLevelPersonDO accessLevelPersonDO=new AccessLevelPersonDO();
				accessLevelPersonDO.setAccessLevelDO(accessLevelPersonDTO.getAccessLevelDO());
				accessLevelPersonDO.setUserDO(s);
				access.add(accessLevelPersonDO);
			}
		}
		
		accessLevelPersonRepository.saveAll(access);
		System.out.println("Successfully saved access level person");
		
		userSynk(accessLevelPersonDTO);
		userAuthorise(accessLevelPersonDTO);
		synkBiodata(accessLevelPersonDTO);
		synkBiophoto(accessLevelPersonDTO);
		userPic(accessLevelPersonDTO);
		template(accessLevelPersonDTO);

	}
	
	void userSynk(AccessLevelPersonDTO accessLevelPersonDTO)
	{

		AccessLevelDO accesslevelDO = accessLevelRepository.findById(accessLevelPersonDTO.getAccessLevelDO()).get();

		DeviceDO devicedo = deviceRepository.findBySn(accesslevelDO.getDoorId().split("_")[0]);
		for(String s : accessLevelPersonDTO.getUserDO().split(",")) {
			UserDO userdo=userRepository.findAllById(s);
			
			if(userdo != null) {
				CmdmapDO cmdmapdo=new CmdmapDO();
				List<CmdmapDO> cmdList=new ArrayList<>();
				
				UserDO user=userRepository.findAllById(s);
				String cmd1="DATA UPDATE user CardNo="+user.getCard()+"\tPin="+user.getPin()+"\tPassword="+user.getPassword()+"\tGroup=0\tStartTime="+user.getStarttime()+"\tEndTime="+user.getEndtime()+"\tName="+user.getName()+"\tPrivilege=0";
				
				cmdmapdo.setSn(devicedo.getDeviceSn());
				cmdmapdo.setDeviID(devicedo.getId());
				cmdmapdo.setCmd(cmd1);
				cmdList.add(cmdmapdo);
				commmandRepository.saveAll(cmdList);
				System.out.println("Successfully saved user list");
			}else {
				System.out.println("user ID doesnt exist in database");
			}
		}	
		
	}
	
	
	void userAuthorise(AccessLevelPersonDTO accessLevelPersonDTO)
	{

		
		for(String s : accessLevelPersonDTO.getUserDO().split(",")) {
			UserDO userdo=userRepository.findAllById(s);
			if(userdo != null) {
				CmdmapDO cmdmapdo1=new CmdmapDO();
				List<CmdmapDO> cmdList=new ArrayList<>();
				AccessLevelDO accesslevelDO = accessLevelRepository.findById(accessLevelPersonDTO.getAccessLevelDO()).get();
				DeviceDO devicedo = deviceRepository.findBySn(accesslevelDO.getDoorId().split("_")[0]);
				
				UserDO user=userRepository.findAllById(s);
				String cmd2 ="DATA UPDATE userauthorize Pin="+user.getPin()+"\tAuthorizeTimezoneId="+accesslevelDO.getTimeSegid()+ "\tAuthorizeDoorId="+accesslevelDO.getDoorId().split("_")[1].replace("Door", "")+"\tDevID=1"; 
				cmdmapdo1.setSn(devicedo.getDeviceSn());
				cmdmapdo1.setDeviID(devicedo.getId());
				cmdmapdo1.setCmd(cmd2);
				cmdList.add(cmdmapdo1);
				commmandRepository.saveAll(cmdList);
				System.out.println("Successfully saved user auth");
			}else {
				System.out.println("userAuthorise doesnt exist");
			}
		}	
		
	}

	void synkBiodata(AccessLevelPersonDTO accessLevelPersonDTO)
	{

		AccessLevelDO accesslevelDO = accessLevelRepository.findById(accessLevelPersonDTO.getAccessLevelDO()).get();

		DeviceDO devicedo = deviceRepository.findBySn(accesslevelDO.getDoorId().split("_")[0]);
		for(String s : accessLevelPersonDTO.getUserDO().split(",")) {
			if(!s.equals("")) {
				CmdmapDO cmdmapdo2=new CmdmapDO();
				List<CmdmapDO> cmdList=new ArrayList<>();
				
				UserDO user=userRepository.findAllById(s);
				BioDataDO bioDataDO= bioDataRepository.findByPinAndSn(user.getPin(), user.getSn());
				if(bioDataDO != null)
				{
				String cmd3 ="DATA UPDATE biodata pin="+user.getPin()+"\tno=0"+"\tindex=0"+bioDataDO.getIndex()+"\tvalid="+bioDataDO.getValid()+"\tduress=0"+"\ttype=8"+"\tmajorver=5"+"\tminorver=0"+"\tformat=0"+"\ttmp="+bioDataDO.getTmp();
				System.out.println("this is biodata");
				System.out.println(bioDataDO);
				cmdmapdo2.setSn(devicedo.getDeviceSn());
				cmdmapdo2.setDeviID(devicedo.getId());
				cmdmapdo2.setCmd(cmd3);
				cmdList.add(cmdmapdo2);
				commmandRepository.saveAll(cmdList);
				System.out.println("Successfully saved biodata");
				}else {
					System.out.println("BioData doesnt exist in database");
				}
			}
		}	
		
	}
	
	
	void synkBiophoto(AccessLevelPersonDTO accessLevelPersonDTO)
	{

		AccessLevelDO accesslevelDO = accessLevelRepository.findById(accessLevelPersonDTO.getAccessLevelDO()).get();

		DeviceDO devicedo = deviceRepository.findBySn(accesslevelDO.getDoorId().split("_")[0]);
		for(String s : accessLevelPersonDTO.getUserDO().split(",")) {
			UserDO userdo=userRepository.findAllById(s);
			BioPhotoDO biophotodo = bioPhotoRepository.findByPinAndSn(userdo.getPin(), userdo.getSn()); 
			if(biophotodo != null) {
				CmdmapDO cmdmapdo3=new CmdmapDO();
				List<CmdmapDO> cmdList=new ArrayList<>();
				
				//UserDO user=userRepository.findAllById(s);
				//BioPhotoDO bioPhotoDO= bioPhotoRepository.findByPinAndSn(user.getPin(), user.getSn());
				
				String cmd4 ="DATA UPDATE BIOPHOTO PIN="+biophotodo.getPin()+"\tType=9"+"\tSize="+"\tContent="+biophotodo.getContent()+"\tFormat=0";
				cmdmapdo3.setSn(devicedo.getDeviceSn());
				cmdmapdo3.setDeviID(devicedo.getId());
				cmdmapdo3.setCmd(cmd4);
				cmdList.add(cmdmapdo3);
				commmandRepository.saveAll(cmdList);
				System.out.println("Successfully saved biophoto");
			}else {
				System.out.println("BioPhoto doesnt exist in database");
			}
		}	
		
	}
	
	void userPic(AccessLevelPersonDTO accessLevelPersonDTO)
	{

		AccessLevelDO accesslevelDO = accessLevelRepository.findById(accessLevelPersonDTO.getAccessLevelDO()).get();

		DeviceDO devicedo = deviceRepository.findBySn(accesslevelDO.getDoorId().split("_")[0]);
		for(String s : accessLevelPersonDTO.getUserDO().split(",")) {
			
			UserDO userdo = userRepository.findAllById(s);
			UserPicDO userPic = userPicRepository.findByPinAndSn(userdo.getPin(), accesslevelDO.getSn());
			if(userPic != null) {
				CmdmapDO cmdmapdo4=new CmdmapDO();
				List<CmdmapDO> cmdList=new ArrayList<>();
				
				//UserDO user=userRepository.findAllById(s);
				//UserPicDO userPicDO = userPicRepository.findByPinAndSn(user.getPin(), user.getSn());
				
				String cmd5 ="DATA UPDATE userpic pin="+userPic.getPin()+"\tsize="+"\tcontent="+userPic.getContent();
				cmdmapdo4.setSn(devicedo.getDeviceSn());
				cmdmapdo4.setDeviID(devicedo.getId());
				cmdmapdo4.setCmd(cmd5);
				cmdList.add(cmdmapdo4);
				commmandRepository.saveAll(cmdList);
				System.out.println("Successfully saved userpic");
			}else {
				System.out.println("userpic doesnt exist in database");
			}
		}	
		
	}
	
	
	void template(AccessLevelPersonDTO accessLevelPersonDTO)
	{
		
		
						
		for(String s : accessLevelPersonDTO.getUserDO().split(",")) {
			UserDO userdo=userRepository.findAllById(s);
			if(s.equals(userdo.getId())) {
				UserDO user=userRepository.findAllById(s);
				List<TemplateV10DO> templatev10do = templateRepository.findByPinAndSn(user.getPin(), user.getSn());
				for (TemplateV10DO templateV10 : templatev10do) {
			
					if(templateV10 != null) {
						List<CmdmapDO> cmdList=new ArrayList<>();
						CmdmapDO cmdmapdo5=new CmdmapDO();
			
						AccessLevelDO accesslevelDO = accessLevelRepository.findById(accessLevelPersonDTO.getAccessLevelDO()).get();
						DeviceDO devicedo = deviceRepository.findBySn(accesslevelDO.getDoorId().split("_")[0]);
						
						String cmd6 = "DATA UPDATE templatev10 Pin="+templateV10.getPin()+"\tFingerID="+templateV10.getFingerId()+"\tValid="+templateV10.getValid()+"\tTemplate="+templateV10.getTemplate();
						cmdmapdo5.setSn(devicedo.getDeviceSn());
						cmdmapdo5.setDeviID(devicedo.getId());
						cmdmapdo5.setCmd(cmd6);
						cmdList.add(cmdmapdo5);
						commmandRepository.saveAll(cmdList);
							}else {
								System.out.println("template doesnt exist in database");
							}
					}
		
			}
		}
		
	}
	
	
}

