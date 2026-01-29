package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "RTlogs")
@Data
public class RTLogsDO 
{

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String id;
	
	@Column(name = "SN")
	public String sn;
	
	@Column(name = "DEVICE_ID")
	public String devId;
	
	@Column(name = "TIME")
	public String time;
	
	@Column(name = "PIN")
	public String pin;
	
	@Column(name = "CARD_NO")
	public String cardNo;
	
	@Column(name = "EVENT_ADDRESS")
	public String eventAddr;
	
	@Column(name = "EVENT")
	public String event;
	
	@Column(name = "INOUT_STATUS")
	public String inoutStatus;
	
	@Column(name = "VERIFY_TYPE")
	public String verifytype;
	
	@Column(name = "INDEX")
	public String index;
	
}
