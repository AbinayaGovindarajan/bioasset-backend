package com.bioasset.bioassetbackend.Repository;
import com.bioasset.bioassetbackend.Modal.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface HospitalRepository extends JpaRepository<Hospital, Long> {

	 Optional<Hospital> findByEmail(String email);
	    boolean existsByEmail(String email);
	    boolean existsByHandle(String handle);
}
