package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "access_group")
@Data
public class AccessGroupDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "GenID", length = 50, nullable = false)
	public String genId;
	
	@Column(name = "NAME")
	public String name;
	
	//@OneToOne
	@Column(name = "TIME_SEG_ID")
	public String timeSegid;
	
	@Column(name = "REMARK")
	public String remark;
	
}
