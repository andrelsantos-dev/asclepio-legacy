package br.com.asclepio.doctors;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;

import br.com.asclepio.doctors.payload.AddressRequest;
import br.com.asclepio.doctors.payload.DoctorRequest;
import br.com.asclepio.patient.Patient;
import br.com.asclepio.patient.payload.PatientPayload;

public class ModelParser {
	private static ModelMapper dtoToDoctorMapper;
	private static ModelMapper simpleMapper;
	
	private static ModelMapper doctorToDtoMapper;
	
	
	static {
		dtoToDoctorMapper = new ModelMapper();
		dtoToDoctorMapper.getConfiguration().setSkipNullEnabled(true);
		dtoToDoctorMapper.addMappings(new PropertyMap<DoctorRequest, Doctor>() {
			  protected void configure() {
				  map().setCouncil(source.retrieveCouncil());
				  map().setOccupation(source.retrieveOccupation());
//				  map().setAddress(parserAddress(source.getAddressRequest()));
			  }
			});
		
		simpleMapper = new ModelMapper();
		
		
		doctorToDtoMapper = new ModelMapper();
		doctorToDtoMapper.getConfiguration().setSkipNullEnabled(true);
		
		doctorToDtoMapper.addMappings(new PropertyMap<Doctor, DoctorRequest>() {
			  protected void configure() {
				  map().setCouncil(source.getCouncil().getId());
				  map().setOccupation(source.getOccupation().getId());
				  map().setAddressRequest(parserAddressToDTO(source.getAddress()));
			  }
			});
		
	}
	
	public static Doctor parser(DoctorRequest dto) {
		return dtoToDoctorMapper.map(dto, Doctor.class);
	}
	
	
	//Patients 
	public static Patient parserDTOToPatient(PatientPayload dto) {
		return simpleMapper.map(dto, Patient.class);
	}
	
	public static PatientPayload parserPatientToDTO(Patient patient) {
		return simpleMapper.map(patient, PatientPayload.class);
	}
	
	public static Patient dtoUpdatePatient(PatientPayload dto, Patient patient) {
		simpleMapper.map(dto, patient);
		return patient;
	}
	

	
	public static Doctor dtoUpdateDoctor(DoctorRequest dto, Doctor doctor) {
		dtoToDoctorMapper.map(dto, doctor);
		return doctor;
	}
	
	
	public static DoctorRequest parserDoctorToDto(Doctor doctor) {
		DoctorRequest d = doctorToDtoMapper.map(doctor, DoctorRequest.class);
		return d;
	}
	
	private static AddressRequest parserAddressToDTO(Address address) {
		AddressRequest a = null;
		if(address != null) {
			a = simpleMapper.map(address, AddressRequest.class);
		}
		
		return a;
	}

}
