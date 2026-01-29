package com.sdkintegration.model.dataobject;


import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Table(name = "accesslevel_person")
@Data
public class AccessLevelPersonDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String id;
	
	@Column(name="ACCESS_LEVEL")
	String accessLevelDO;
	
	@Column(name="PERSONNEL")
	String userDO;
	
}
