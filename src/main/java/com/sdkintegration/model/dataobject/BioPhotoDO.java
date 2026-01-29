package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@Table(name = "biophoto",uniqueConstraints = @UniqueConstraint(columnNames = {"PIN","SN","TYPE"}))
@Data
public class BioPhotoDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String Id;
	
	@Column(name = "PIN")
	public String pin;
	
	@Column(name = "SN")
	public String sn;
	
	@Column(name = "FILE_NAME")
	public String fileName;
	
	@Column(name = "TYPE")
	public String type;
	
	@Column(name = "SIZE")
	public String size;
	
	@Column(name = "CONTENT")
	public String content;
	
}
