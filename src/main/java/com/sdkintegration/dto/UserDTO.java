package com.sdkintegration.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class UserDTO {
	
	private String id;
	
	private String pin;
	
	private String name;
	
	private String card;
	
	private String password;
	
	private String starttime;
	
	private String endtime;
	
	private String photo;
}
