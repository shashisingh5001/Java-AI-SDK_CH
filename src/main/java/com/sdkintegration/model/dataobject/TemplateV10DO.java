package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "templatev10")
@Data
public class TemplateV10DO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String id;
	 
	@Column(name = "SIZE")
	public String size;
	
	@Column(name = "UID")
	public String uid;
	
	@Column(name = "PIN")
	public String pin;
	
	@Column(name = "FINGERID")
	public String fingerId;
	
	@Column(name = "VALID")
	public String valid;
	
	@Column(name = "TEMPLATE")
	public String template;
	
	@Column(name = "SN")
	public String sn;
	
	
}
