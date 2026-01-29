package com.sdkintegration.serviceImpl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.mapping.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ResponseBody;

import com.sdkintegration.model.dataobject.TimeDO;
import com.sdkintegration.repository.TimeZoneRepository;
import com.sdkintegration.service.TimeZoneService;


@Service
@Transactional
public class TimeZoneServiceImpl implements TimeZoneService{
	
	@Autowired
	TimeZoneRepository timeZoneRepository;
	
	@Override
	public void saveTimeZone(TimeDO timedo) {
		
		TimeDO timedo1=new TimeDO();
		timedo1.setTimeZone(timedo.getTimeZone());
		timedo1.setDesc(timedo.getDesc());
		timedo1.setMonstart1(timedo.getMonstart1());
		timedo1.setMonend1(timedo.getMonend1());
		timedo1.setMonstart2(timedo.getMonend2());
		timedo1.setMonend2(timedo.getMonend2());
		timedo1.setMonstart3(timedo.getMonstart3());
		timedo1.setMonend3(timedo.getMonend3());
		timedo1.setTuestart1(timedo.getTuestart1());
		timedo1.setTueend1(timedo.getTueend1());
		timedo1.setTuestart2(timedo.getTuestart2());
		timedo1.setTueend2(timedo.getTueend2());
		timedo1.setTuestart3(timedo.getTuestart3());
		timedo1.setTueend3(timedo.getTueend3());
		timedo1.setWedstart1(timedo.getWedstart1());
		timedo1.setWedend1(timedo.getWedend1());
		timedo1.setWedstart2(timedo.getWedstart2());
		timedo1.setWedend2(timedo.getWedend2());
		timedo1.setWedstart3(timedo.getWedstart3());
		timedo1.setWedend3(timedo.getWedend3());
		timedo1.setThustart1(timedo.getThustart1());
		timedo1.setThuend1(timedo.getThuend1());
		timedo1.setThustart2(timedo.getThustart2());
		timedo1.setThuend2(timedo.getThuend2());
		timedo1.setThustart3(timedo.getThustart3());
		timedo1.setThuend3(timedo.getThuend3());
		timedo1.setFristart1(timedo.getFristart1());
		timedo1.setFriend1(timedo.getFriend1());
		timedo1.setFristart2(timedo.getFristart2());
		timedo1.setFriend2(timedo.getFriend2());
		timedo1.setFristart3(timedo.getFristart3());
		timedo1.setFriend3(timedo.getFriend3());
		timedo1.setSatstart1(timedo.getSatstart1());
		timedo1.setSatend1(timedo.getSatend1());
		timedo1.setSatstart2(timedo.getSatstart2());
		timedo1.setSatend2(timedo.getSatend2());
		timedo1.setSatstart3(timedo.getSatstart3());
		timedo1.setSatend3(timedo.getSatend3());
		timedo1.setSunstart1(timedo.getSunstart1());
		timedo1.setSunend1(timedo.getSunend1());
		timedo1.setSunstart2(timedo.getSunstart2());
		timedo1.setSunend2(timedo.getSunend2());
		timedo1.setSunstart3(timedo.getSunstart3());
		timedo1.setSunend3(timedo.getSunend3());
		timedo1.setHol1start1(timedo.getHol1start1());
		timedo1.setHol1end1(timedo.getHol1end1());
		timedo1.setHol1start2(timedo.getHol1start2());
		timedo1.setHol1end2(timedo.getHol1end2());
		timedo1.setHol1start3(timedo.getHol1start3());
		timedo1.setHol1end3(timedo.getHol1end3());
		timedo1.setHol2start1(timedo.getHol2start1());
		timedo1.setHol2end1(timedo.getHol2end1());
		timedo1.setHol2start2(timedo.getHol2start2());
		timedo1.setHol2end2(timedo.getHol2end2());
		timedo1.setHol2start3(timedo.getHol2start3());
		timedo1.setHol2end3(timedo.getHol2end3());
		timedo1.setHol3start1(timedo.getHol3start1());
		timedo1.setHol3end1(timedo.getHol3end1());
		timedo1.setHol3start2(timedo.getHol3start2());
		timedo1.setHol3end2(timedo.getHol3end2());
		timedo1.setHol3start3(timedo.getHol3start3());
		timedo1.setHol3end3(timedo.getHol3end3());
		timeZoneRepository.save(timedo1);
		System.out.println("Successfully Saved Time Zone");
		
	}

}
