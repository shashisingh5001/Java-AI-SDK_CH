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
@Table(name = "User1",uniqueConstraints = @UniqueConstraint(columnNames = {"PIN","SN"}))
@Data
public class UserDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String id;
	
	@Column(name = "PIN")
	public String pin;
	
	@Column(name = "SN")
	public String sn;
	
	@Column(name = "NAME")
	public String name;
	 
	@Column(name = "CARD")
	public String card;
	
	@Column(name = "PASSWORD")
	public String password;
	
	@Column(name = "START_TIME")
	public String starttime;
	
	@Column(name = "END_TIME")
	public String endtime;
	
	@Column(name = "PHOTO",columnDefinition = "text")
	public String photo;
	
}
