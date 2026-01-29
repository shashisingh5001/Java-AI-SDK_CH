package com.sdkintegration.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class AuthGroupMapDTO {

	public String Id;
	
	public String name;
	
	public String timeSegid;
}
