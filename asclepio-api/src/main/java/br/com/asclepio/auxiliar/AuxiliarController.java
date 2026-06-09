package br.com.asclepio.auxiliar;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.asclepio.auth.payload.ApiResponse;

@RestController
@RequestMapping("/api/aux")
public class AuxiliarController {
	@Autowired
	CouncilDao councilDao;
	
	@Autowired
	OccupationDao occupationDao;
	
	@Autowired
	MedicineDao medicineDao;
	
	@Autowired
	ExamDao examDao;
	
	@GetMapping(path = {"/council"})
	public List<Council> getCouncils(){
		return councilDao.findAll();
	}
	
	@GetMapping(path = {"/occupationCode"})
	public List<Occupation> getOccupationCodes(){
		return occupationDao.findAll();
	}
	
	@GetMapping(path = {"/medicine/total"})
	public ApiResponse getMedicinesTotal(){
		Long r = medicineDao.count(); 
		return ApiResponse.sucessGet(r);
	}
	
	@GetMapping(path = {"/medicine"})
	public ApiResponse getMedicines(@RequestParam(value = "page", required=false) Integer page,
			@RequestParam(value = "query", required=false) String query){
		Page<Medicine> medicines;
		page = page == null ? 0 : page;
		if(StringUtils.hasText(query)) {
			medicines = medicineDao.findBy(query, PageRequest.of(page, 10));
		}else {
			medicines = medicineDao.findByActiveTrue(PageRequest.of(page, 10)); 
		}
			
		return ApiResponse.sucessGet(medicines.getContent());
		
	}
	
	@GetMapping(path = {"/medicine/select"})
	public List<Medicine> getMedicinesSelect(@RequestParam(value = "query", required=false) String query){
		Page<Medicine> medicines;
		
		if(StringUtils.hasText(query)) {
			medicines = medicineDao.findBy(query, PageRequest.of(0, 10));
		}else {
			medicines = medicineDao.findAll(PageRequest.of(0, 10)); 
		}
			
		return medicines.getContent();
		
	}
	
	@GetMapping(path = {"/medicine/{id}"})
	public ApiResponse getMedicine(@PathVariable("id") Long id){
		Optional<Medicine> o = medicineDao.findById(id);
		ApiResponse r;
		
		if(o.isPresent()) {
			r = ApiResponse.sucessGet(o.get());
		}else {
			r = ApiResponse.erro("Objeto não encontrado");
		}
		
		return r;
	}
	
	@PutMapping(path = {"/medicine"})
	public ApiResponse updateMedicine(@RequestBody Medicine medicine){
		medicine = medicineDao.save(medicine);
		return ApiResponse.sucessUpdate(medicine);
	}
	
	@PostMapping(path = {"/medicine"})
	public ApiResponse createMedicine(@RequestBody Medicine medicine){
		medicine = medicineDao.save(medicine);
		return ApiResponse.sucessUpdate(medicine);
	}
	
	@DeleteMapping(path = {"/medicine/{id}"})
	public ApiResponse deleteMedicine(@PathVariable("id") Long id){
		Optional<Medicine> m = medicineDao.findById(id);
		
		if(m.isPresent()) {
			Medicine medicine = m.get();
			try {
				medicineDao.deleteById(id);			
			}catch (Exception e) {
				medicine.setActive(Boolean.FALSE);
				medicineDao.save(medicine);
			}			
		}
		return ApiResponse.sucessDelete();
	}
	
	@GetMapping(path = {"/exam"})
	public List<Exam> getExamSelect(@RequestParam(value = "query", required=false) String query){
		Page<Exam> exams;
		
		if(StringUtils.hasText(query)) {
			exams = examDao.findBy(query, 0);
		}else {
			exams = examDao.findAll(PageRequest.of(0, 10)); 
		}
			
		return exams.getContent();
		
	}
}
