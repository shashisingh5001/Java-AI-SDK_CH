package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.persistence.Id;

@Entity
@Table(name = "authGroupMap")
@Data
public class AuthGroupMapDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String Id;
	
	@Column(name = "NAME")
	public String name;
	
	@Column(name = "TIMEZONE")
	public String timeZone;
	
	@Column(name = "USERID")
	public String id;
}
