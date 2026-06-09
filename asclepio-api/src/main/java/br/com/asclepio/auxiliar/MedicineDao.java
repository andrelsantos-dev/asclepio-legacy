package br.com.asclepio.auxiliar;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface MedicineDao extends PagingAndSortingRepository<Medicine, Long> {
	
	//Page<Medicine> findByGenericNameContainingOrFactoryNameContaining(String genericName, String factoryName, Pageable pageable);
	
	@Query("from Medicine m where m.genericName like %:query% or m.factoryName like %:query% ")
	Page<Medicine> findBy(@Param("query") String query, Pageable page);
	
	Page<Medicine> findByActiveTrue(Pageable page);
}
