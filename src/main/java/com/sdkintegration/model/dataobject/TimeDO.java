package com.sdkintegration.model.dataobject;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "time")
@Data
public class TimeDO {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Time_seg_ID") 
	public Integer timeSegid;
	
	@Column(name = "DSCRIPTION")
	public String desc;
	
	@Column(name = "TIME_ZONE")
	public String timeZone;
	
	@Column(name = "MONSTART1",columnDefinition = "varchar(6) default '00:00'")
    public String monstart1;
	
	@Column(name = "MONEND1",columnDefinition = "varchar(6) default '00:00'")
	public String monend1;
	
	@Column(name = "MONSTART2",columnDefinition = "varchar(6) default '00:00'")
	public String monstart2;
	
	@Column(name = "MONEND2",columnDefinition = "varchar(6) default '00:00'")
	public String monend2;
	
	@Column(name = "MONSTART3",columnDefinition = "varchar(6) default '00:00'")
	public String monstart3;
	
	@Column(name = "MONEND3",columnDefinition = "varchar(6) default '00:00'")
	public String monend3;
	
	@Column(name = "TUESTART1",columnDefinition = "varchar(6) default '00:00'")
	public String tuestart1;
	
	@Column(name = "TUEEND1",columnDefinition = "varchar(6) default '00:00'")
	public String tueend1;
	
	@Column(name = "TUESTART2",columnDefinition = "varchar(6) default '00:00'")
	public String tuestart2;
	
	@Column(name = "TUEEND2",columnDefinition = "varchar(6) default '00:00'")
	public String tueend2;
	
	@Column(name = "TUESTART3",columnDefinition = "varchar(6) default '00:00'")
	public String tuestart3;
	
	@Column(name = "TUEEND3",columnDefinition = "varchar(6) default '00:00'")
	public String tueend3;
	
	@Column(name = "WEDSTART1",columnDefinition = "varchar(6) default '00:00'")
	public String wedstart1;
	
	@Column(name = "WEDEND1",columnDefinition = "varchar(6) default '00:00'")
	public String wedend1;
	
	@Column(name = "WEDSTART2",columnDefinition = "varchar(6) default '00:00'")
	public String wedstart2;
	
	@Column(name = "WEDEND2",columnDefinition = "varchar(6) default '00:00'")
	public String wedend2;
	
	@Column(name = "WEDSTART3",columnDefinition = "varchar(6) default '00:00'")
	public String wedstart3;
	
	@Column(name = "WEDEND3",columnDefinition = "varchar(6) default '00:00'")
	public String wedend3;
	
	@Column(name = "THUSTART1",columnDefinition = "varchar(6) default '00:00'")
	public String thustart1;
	
	@Column(name = "THUEND1",columnDefinition = "varchar(6) default '00:00'")
	public String thuend1;
	
	@Column(name = "THUSTART2",columnDefinition = "varchar(6) default '00:00'")
	public String thustart2;
	
	@Column(name = "THUEND2",columnDefinition = "varchar(6) default '00:00'")
	public String thuend2;
	
	@Column(name = "THUSTART3",columnDefinition = "varchar(6) default '00:00'")
	public String thustart3;
	
	@Column(name = "THUEND3",columnDefinition = "varchar(6) default '00:00'")
	public String thuend3;
	
	@Column(name = "FRISTART1",columnDefinition = "varchar(6) default '00:00'")
	public String fristart1;
	
	@Column(name = "FRIEND1",columnDefinition = "varchar(6) default '00:00'")
	public String friend1;
	
	@Column(name = "FRISTART2",columnDefinition = "varchar(6) default '00:00'")
	public String fristart2;
	
	@Column(name = "FRIEND2",columnDefinition = "varchar(6) default '00:00'")
	public String friend2;
	
	@Column(name = "FRISTART3",columnDefinition = "varchar(6) default '00:00'")
	public String fristart3;
	
	@Column(name = "FRIEND3",columnDefinition = "varchar(6) default '00:00'")
	public String friend3;
	
	@Column(name = "SATSTART1",columnDefinition = "varchar(6) default '00:00'")
	public String satstart1;
	
	@Column(name = "SATEND1",columnDefinition = "varchar(6) default '00:00'")
	public String satend1;
	
	@Column(name = "SATSTART2",columnDefinition = "varchar(6) default '00:00'")
	public String satstart2;
	
	@Column(name = "SATEND2",columnDefinition = "varchar(6) default '00:00'")
	public String satend2;
	
	@Column(name = "SATSTART3",columnDefinition = "varchar(6) default '00:00'")
	public String satstart3;
	
	@Column(name = "SATEND3",columnDefinition = "varchar(6) default '00:00'")
	public String satend3;
	
	@Column(name = "SUNSTART1",columnDefinition = "varchar(6) default '00:00'")
	public String sunstart1;
	
	@Column(name = "SUNEND1",columnDefinition = "varchar(6) default '00:00'")
	public String sunend1;
	
	@Column(name = "SUNSTART2",columnDefinition = "varchar(6) default '00:00'")
	public String sunstart2;
	
	@Column(name = "SUNEND2",columnDefinition = "varchar(6) default '00:00'")
	public String sunend2;
	
	@Column(name = "SUNSTART3",columnDefinition = "varchar(6) default '00:00'")
	public String sunstart3;
	
	@Column(name = "SUNEND3",columnDefinition = "varchar(6) default '00:00'")
	public String sunend3;
	
	@Column(name = "HOL1START1",columnDefinition = "varchar(6) default '00:00'")
	public String hol1start1;
	
	@Column(name = "HOL1END1",columnDefinition = "varchar(6) default '00:00'")
	public String hol1end1;
	
	@Column(name = "HOL1START2",columnDefinition = "varchar(6) default '00:00'")
	public String hol1start2;
	
	@Column(name = "HOL1END2",columnDefinition = "varchar(6) default '00:00'")
	public String hol1end2;
	
	@Column(name = "HOL1START3",columnDefinition = "varchar(6) default '00:00'")
	public String hol1start3;
	
	@Column(name = "HOL1END3",columnDefinition = "varchar(6) default '00:00'")
	public String hol1end3;
	
	@Column(name = "HOL2START1",columnDefinition = "varchar(6) default '00:00'")
	public String hol2start1;
	
	@Column(name = "HOL2END1",columnDefinition = "varchar(6) default '00:00'")
	public String hol2end1;
	
	@Column(name = "HOL2START2",columnDefinition = "varchar(6) default '00:00'")
	public String hol2start2;
	
	@Column(name = "HOL2END2",columnDefinition = "varchar(6) default '00:00'")
	public String hol2end2;
	
	@Column(name = "HOL2END3",columnDefinition = "varchar(6) default '00:00'")
	public String hol2end3;
	
	@Column(name = "HOL2START3",columnDefinition = "varchar(6) default '00:00'")
	public String hol2start3;
	
	@Column(name = "HOL3START1",columnDefinition = "varchar(6) default '00:00'")
	public String hol3start1;
	
	@Column(name = "HOL3END1",columnDefinition = "varchar(6) default '00:00'")
	public String hol3end1;
	
	@Column(name = "HOL3START2",columnDefinition = "varchar(6) default '00:00'")
	public String hol3start2;
	
	@Column(name = "HOL3END2",columnDefinition = "varchar(6) default '00:00'")
	public String hol3end2;
	
	@Column(name = "HOL3START3",columnDefinition = "varchar(6) default '00:00'")
	public String hol3start3;
	
	@Column(name = "HOL3END3",columnDefinition = "varchar(6) default '00:00'")
	public String hol3end3;
	
	

}
