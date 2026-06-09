package br.com.asclepio.booking.payload;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;

import br.com.asclepio.appointment.Anamnese;
import br.com.asclepio.appointment.payload.AnamnesePayload;
import br.com.asclepio.booking.Booking;

public class ModelParserBooking {
	
	private static ModelMapper dtoToBookingMapper;
	private static ModelMapper bookingToDtoMapper;
	
	private static ModelMapper dtoToAnamneseMapper;
	private static ModelMapper anamneseToDtoMapper;
	
	static {
		
		// BOOKING
		
		dtoToBookingMapper = new ModelMapper();
		dtoToBookingMapper.getConfiguration().setSkipNullEnabled(true);
		dtoToBookingMapper.addMappings(new PropertyMap<BookingPayload, Booking>() {
			  protected void configure() {
				  map().setPatient(source.retrievePatient());
				  map().setDoctor(source.retrieveDoctor());
			  }
			});
		
		bookingToDtoMapper = new ModelMapper();
		bookingToDtoMapper.getConfiguration().setSkipNullEnabled(true);
		
		bookingToDtoMapper.addMappings(new PropertyMap<Booking, BookingPayload>() {
			  protected void configure() {
				 map().setDoctor(source.getDoctorId());
				 map().setDoctorName(source.getDoctor().getName());
				 
				 map().setPatientName(source.retrievePatientName());
				 map().setPatient(source.getPatientId());
				  
				  map().setEndTime(source.getEnd());
				  map().setStartTime(source.getStart());
			  }
			});
		
		// ANAMNESE
		dtoToAnamneseMapper = new ModelMapper();
		dtoToAnamneseMapper.getConfiguration().setSkipNullEnabled(true);
		dtoToAnamneseMapper.addMappings(new PropertyMap<AnamnesePayload, Anamnese>() {
			  protected void configure() {
				  map().setPatient(source.retrievePatient());
				  map().setDoctor(source.retrieveDoctor());
			  }
			});
		
		anamneseToDtoMapper = new ModelMapper();
		anamneseToDtoMapper.getConfiguration().setSkipNullEnabled(true);
		
		anamneseToDtoMapper.addMappings(new PropertyMap<Anamnese, AnamnesePayload>() {
			  protected void configure() {
				 map().setDoctor(source.getDoctorId());
				 map().setDoctorName(source.getDoctor().getName());
				 
				 map().setPatientName(source.getPatient().getName());
				 map().setPatient(source.getPatient().getId());
			  }
			});
		
	}
	
	public static Booking dtoToBooking(BookingPayload dto) {
		return dtoToBookingMapper.map(dto, Booking.class);
	}
	
	public static BookingPayload bookingToDto(Booking booking) {
		return bookingToDtoMapper.map(booking, BookingPayload.class);
	}
	
	public static Anamnese dtoToAnamnese(AnamnesePayload dto) {
		return dtoToAnamneseMapper.map(dto, Anamnese.class);
	}
	
	public static AnamnesePayload anamneseToDto(Anamnese anamnese) {
		return anamneseToDtoMapper.map(anamnese, AnamnesePayload.class);
	}
	
	public static Anamnese dtoUpdateAnamnese(AnamnesePayload dto, Anamnese a) {
		anamneseToDtoMapper.map(dto, a);
		return a;
	}
	

}
