package com.sdkintegration.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class AccessLevelDTO {

	private String code;
	
	private String accesslevel;
	
	private String tiomeZone;
	
	private String doorId;
	
	private Integer timeSegid;
	
}