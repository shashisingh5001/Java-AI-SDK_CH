package com.sdkintegration.serviceImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sdkintegration.cmd.Cmd;
import com.sdkintegration.model.dataobject.CmdmapDO;
import com.sdkintegration.model.dataobject.DeviceDO;
import com.sdkintegration.repository.CommandRepository;
import com.sdkintegration.repository.DeviceRepository;
import com.sdkintegration.service.CommandService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
@Transactional
public class CommandServiceImpl implements CommandService{

	@Autowired
	CommandRepository commandRepository;
	
	@Autowired
	DeviceRepository deviceRepository;
	
	CmdmapDO cmdmapdo=new CmdmapDO();

	DeviceDO devicedo=new DeviceDO();
	
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String ret = "{\"ret\":\"ok\"}";
		try {
			String cmd = "";
			
			String sn = request.getParameter("sn");
			String devId = request.getParameter("devId");
		
			String cmdType = request.getParameter("cmdType");
			if (null != cmdType && cmdType.length() > 0) {
				if (cmdType.equals("openDoor")) {// ◎command that has already been defined
					cmd = Cmd.openDoor();
				} else if (cmdType.equals("userDefined")) {
					String originalCmd = request.getParameter("originalCmd");// original command
					if (originalCmd != null && !originalCmd.trim().equals("")) {
						cmd = originalCmd;
						
					}
				}
			}
			if (cmd != null && cmd.length() > 0) {
				System.out.println("hey it's me command");
				System.out.println(cmd);
				Cmd.addDevCmd(sn, cmd);
				cmdmapdo.setCmd(cmd);
				cmdmapdo.setSn(sn);
				cmdmapdo.setDeviID(devId);
				commandRepository.save(cmdmapdo);
				System.out.println("command Saved");
			}
			
		} catch (Exception e) {
			ret = "{\"ret\":\"error\"}";
		}
		PrintWriter out = response.getWriter();
		out.write(ret);
		out.flush();
		out.close();

	}


	
//	@Override
//	public void saveUser(CmdmapDTO cmddto) {
//			
//	}



	@Override
	public CmdmapDO findById(Long Id) {
		return commandRepository.getById(Id);
	}



	@Override
	public List<CmdmapDO> getAllCmd() {
	
		return commandRepository.findAll();
	}



	
}
