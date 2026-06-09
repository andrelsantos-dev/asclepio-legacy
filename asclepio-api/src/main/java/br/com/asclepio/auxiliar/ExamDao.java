package br.com.asclepio.auxiliar;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface ExamDao extends PagingAndSortingRepository<Exam, Long> {
	
	Page<Exam> findByCodeContainingOrDescriptionContaining(String code, String description, Pageable pageable);
	
	default Page<Exam> findBy(String query, int page) {
	    return findByCodeContainingOrDescriptionContaining(query, query, PageRequest.of(page, 10));
	}
}
