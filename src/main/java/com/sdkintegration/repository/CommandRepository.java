package com.sdkintegration.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sdkintegration.model.dataobject.CmdmapDO;


@Repository
public interface CommandRepository extends JpaRepository<CmdmapDO, Long> {

	@Query("Select c from CmdmapDO c where c.sn=:sn and c.cmdRet=null")
	List<CmdmapDO> findTop10CommandBySn(@Param("sn") String sn, Pageable page);

}
