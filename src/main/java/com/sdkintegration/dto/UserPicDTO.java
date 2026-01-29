package com.sdkintegration.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class UserPicDTO {
	
	public String Id;
	
	public String pin;
	
	public String fileName;
	
	public String size;
	
	public String content;
	
}
