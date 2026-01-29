package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "ACCESSLEVEL")
@Data
public class AccessLevelDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String id;
	
	@Column(name = "CODE")
	public String code;
	
	@Column(name = "ACCESS_LEVEL")
	public String accesslevel;
	
	@Column(name = "TIME_ZONE")
	public String tiomeZone;
	
	@Column(name = "DOOR_ID")
	public String doorId;
	
	@Column(name = "Time_seg_ID") 
	public Integer timeSegid;
	
	@Column(name = "SN")
	public String sn;
	
}
