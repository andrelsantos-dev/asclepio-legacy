package br.com.asclepio.employees;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.asclepio.auth.payload.ApiResponse;

@RestController
@RequestMapping("/api/")
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	@GetMapping(path = {"/receptionist"})
	public ApiResponse getRecepcionists(){
		return ApiResponse.sucessGet(employeeService.getAllRecepcionist());
	}
	
	@GetMapping(path = {"/receptionist/{id}"})
	public ApiResponse getRecepcionist(@PathVariable("id") Long id){
		Optional<Receptionist> o = employeeService.getRecepcionist(id);
		ApiResponse r;
		
		if(o.isPresent()) {
			r = ApiResponse.sucessGet(o.get());
		}else {
			r = ApiResponse.erro("Objeto não encontrado");
		}
		
		return r;
	}
	
	@PutMapping(path = {"/receptionist"})
	public ApiResponse updateRecepcionist(@RequestBody Receptionist recepcionist){
		recepcionist = employeeService.updateRecepcionist(recepcionist);
		return ApiResponse.sucessUpdate(recepcionist);
	}
	
	@PostMapping(path = {"/receptionist"})
	public ApiResponse createMedicine(@RequestBody Receptionist recepcionist){
		recepcionist = employeeService.createRecepcionist(recepcionist);
		return ApiResponse.sucessUpdate(recepcionist);
	}
	
	@DeleteMapping(path = {"/receptionist/{id}"})
	public ApiResponse deleteMedicine(@PathVariable("id") Long id){
		employeeService.deleteRecepcionist(id);
		return ApiResponse.sucessDelete();
	}
	
	
	@GetMapping(path = {"/administrator"})
	public ApiResponse getAdministrators(){
		return ApiResponse.sucessGet(employeeService.getAllAdministrator());
	}
	
	@GetMapping(path = {"/administrator/{id}"})
	public ApiResponse getAdministrator(@PathVariable("id") Long id){
		Optional<Administrator> o = employeeService.getAdministrator(id);
		ApiResponse r;
		
		if(o.isPresent()) {
			r = ApiResponse.sucessGet(o.get());
		}else {
			r = ApiResponse.erro("Objeto não encontrado");
		}
		
		return r;
	}
	
	@PutMapping(path = {"/administrator"})
	public ApiResponse updateAdministrator(@RequestBody Administrator administrator){
		administrator = employeeService.updateAdministrator(administrator);
		return ApiResponse.sucessUpdate(administrator);
	}
	
	@PostMapping(path = {"/administrator"})
	public ApiResponse createAdministrator(@RequestBody Administrator administrator){
		administrator = employeeService.createAdministrator(administrator);
		return ApiResponse.sucessUpdate(administrator);
	}
	
	@DeleteMapping(path = {"/administrator/{id}"})
	public ApiResponse deleteAdministrator(@PathVariable("id") Long id){
		employeeService.deleteAdministrator(id);
		return ApiResponse.sucessDelete();
	}

}
