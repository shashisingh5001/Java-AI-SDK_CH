package com.sdkintegration.model.dataobject;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Entity
@Table(name = "cmdMap")
@Data
public class CmdmapDO {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "ID", length = 50, nullable = false)
	public Long id;
	
	@Column(name = "CREATED_AT", updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	public Date createdAt=new Date();

	@Column(name = "UPDATED_AT")
	@Temporal(TemporalType.TIMESTAMP)
	public Date updatedAt;

	@Column(name = "COMMAND", columnDefinition = "text")
	public String cmd;
	
	@Column(name = "COMMRETURN")
	public String cmdRet;
	
	@Column(name = "DEV_ID")
	public String deviID; 
	
	@Column(name = "SN")
	public String sn; 
}
