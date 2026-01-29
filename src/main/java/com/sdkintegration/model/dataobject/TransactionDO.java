package com.sdkintegration.model.dataobject;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "transaction")
@Data
public class TransactionDO {

	@Id
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	@Column(name = "ID", length = 50, nullable = false)
	public String id;
	
	@Column(name = "CARD_NO")
	public String cardNo;
	
	@Column(name = "PIN")
	public String pin;
	
	@Column(name = "VERIFIED")
	public String verified;
	
	@Column(name = "DOOR_ID")
	public String doorId;
	
	@Column(name = "EVENT_TYPE")
	public String eventType;
	
	@Column(name = "INOUTSTATE")
	public String inoutState;
	
	@Column(name = "TIME_SECOND")
	public String timeSecond;
	
	@Column(name = "INDEX")
	public String index;
	
	@Column(name = "MASKFLAG")
	public String maskFag;
	
	@Column(name = "TEMPERATURE")
	public String temperature;
	
}
