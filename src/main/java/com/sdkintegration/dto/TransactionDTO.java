package com.sdkintegration.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class TransactionDTO {

	private String id;
	
	private String cardNo;
	
	private String pin;
	
	private String verified;
	
	private String doorId;
	
	private String eventType;
	
	private String inoutState;
	
	private String timeSecond;
	
	private String index;
	
	private String maskFag;
	
	private String temperature;
	
	
}
