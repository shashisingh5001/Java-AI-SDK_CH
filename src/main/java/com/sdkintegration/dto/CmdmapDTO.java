package com.sdkintegration.dto;

import java.util.Date;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class CmdmapDTO {

	private String cmdId;
	
	private Date createdAt=new Date();
	
	private Date updatedAt;
	
	private String cmd;
	
	private String cmdRet;
	
	private String sn;
	
}
