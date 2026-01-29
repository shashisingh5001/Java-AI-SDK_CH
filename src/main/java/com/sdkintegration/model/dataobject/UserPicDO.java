package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "userpic")
@Data
public class UserPicDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String Id;
	
	@Column(name = "PIN")
	public String pin;
	
	@Column(name = "FILE_NAME")
	public String fileName;
	
	@Column(name = "SIZE")
	public String size;
	
	@Column(name = "CONTENT")
	public String content;
	
	@Column(name = "SN")
	public String sn;
}
