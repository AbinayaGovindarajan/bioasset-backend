package com.bioasset.bioassetbackend.Repository;
import com.bioasset.bioassetbackend.Modal.ServiceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, Long> {

	 @Query("SELECT s FROM ServiceRecord s WHERE s.deviceId IN " +
	           "(SELECT d.id FROM Device d WHERE d.hospitalId = :hospitalId) " +
	           "ORDER BY s.serviceDate DESC")
	    List<ServiceRecord> findAllByHospital(@Param("hospitalId") Long hospitalId);
	
}
