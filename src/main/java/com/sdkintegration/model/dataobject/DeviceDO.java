package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import jakarta.persistence.Id;

import java.util.Date;


import org.hibernate.annotations.GenericGenerator;

import lombok.Data;

@Entity
@Table(name = "DEVICE")
@Data
public class DeviceDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String id;

	@Column(name = "CREATED_AT", updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	public Date createdAt=new Date();

	@Column(name = "DEVICE_SN")
	public String deviceSn;
	
	@Column(name = "DEVICE_NAME")
	public String deviceName;
	
	@Column(name = "Registrycode")
	public String registryCode;
	
    @Column(name = "PUSH_VERSION")
    public String pushVersion;
    
	@Column(name = "DOOR_OPERATION")
	public String doorOperation;

	@Column(name = "IP_ADDRESS")
	public String ipAddress;
	
	@Column(name = "MAX_USER_COUNT")
	public String maxUserCount;
}
