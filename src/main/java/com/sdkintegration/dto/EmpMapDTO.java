package com.sdkintegration.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class EmpMapDTO {

	private String cardNo;
	
	private String pin;
	
	private String password;
	
	private String startTime;
	
	private String endTime;
	
	private String name;
	
	private String superAuthorize;
	
	private String disable;
}
