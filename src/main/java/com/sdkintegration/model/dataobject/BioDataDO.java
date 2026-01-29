package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "biodata")
@Data
public class BioDataDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String Id;
	
	@Column(name = "PIN")
	public String pin;
	
	@Column(name = "SN")
	public String sn;
	
	@Column(name = "NO")
	public String no;
	
	@Column(name = "INDEX")
	public String index;
	
	@Column(name = "VALID")
	public String valid;
	
	@Column(name = "DURESS")
	public String duress;
	
	@Column(name = "TYPE")
	public String type;
	
	@Column(name = "MAJORVER")
	public String majorver;
	
	@Column(name = "MINORVER")
	public String minorver;
	
	@Column(name = "FORMAT")
	public String format;
	
	@Column(name = "TMP")
	public String tmp;
	
}
