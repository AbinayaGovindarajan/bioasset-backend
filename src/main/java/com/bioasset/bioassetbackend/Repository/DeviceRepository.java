package com.bioasset.bioassetbackend.Repository;
import com.bioasset.bioassetbackend.Modal.Device;
import com.bioasset.bioassetbackend.Modal.DeviceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface DeviceRepository extends JpaRepository<Device, Long> {

	List<Device> findByHospitalId(Long hospitalId);
    List<Device> findByHospitalIdOrderByNextDueDateAsc(Long hospitalId);
    boolean existsByHospitalIdAndSerialNo(Long hospitalId, String serialNo);

    long countByHospitalId(Long hospitalId);
    long countByHospitalIdAndStatus(Long hospitalId, DeviceStatus status);
    long countByHospitalIdAndNextDueDateBetween(Long hospitalId, LocalDate from, LocalDate to);
    long countByHospitalIdAndNextDueDateBefore(Long hospitalId, LocalDate date);

}
