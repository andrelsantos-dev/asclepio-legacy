package br.com.asclepio.doctors;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.asclepio.doctors.payload.DoctorRequest;

public interface DoctorDao extends JpaRepository<Doctor, Long>{
	
	@Query("SELECT "
			+ "new br.com.asclepio.doctors.payload.DoctorRequest(d.id, o.description,d.name, d.register, d.cellPhone)"
			+ " FROM Doctor d inner join d.occupation o WHERE "
			+ "  d.active = true and ( LOWER(d.name) like '%LOWER(:param)%' or d.register = :param )")
    public List<DoctorRequest> findDoctorRequestByParam(@Param("param") String param);
	
	@Query("SELECT new br.com.asclepio.doctors.payload.DoctorRequest(d.id, o.description,d.name, d.register, d.cellPhone)"
			+ " FROM Doctor d  inner join d.occupation o where d.active = true ")
    public List<DoctorRequest> findAllDoctorRequest();
	
	List<Doctor> findByActiveTrue();

}
