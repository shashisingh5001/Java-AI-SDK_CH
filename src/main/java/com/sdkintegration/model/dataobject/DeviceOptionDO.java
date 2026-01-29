package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "DEVICE_OPTION")
@Data
public class DeviceOptionDO {
	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String id;
	
	@Column(name = "DEV_ID")
	public String devId;
	
	@Column(name = "OPTION_NAME")
	public String optionName;
	
	@Column(name = "OPTION_VALUE")
	public String optionValue;

}
