package com.sdkintegration.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class EmpAuthMapDTO {

	public String id;
	
	public String empId;
	
}
