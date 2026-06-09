package br.com.asclepio.exception;

public class InvalidEntityException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	private static final String messageFormat = "Campo Obrigatório: %s ";
	private String field;
	
	public InvalidEntityException(String message) {
		super(message);
	}
	
	public InvalidEntityException(String field, String message) {
		super(String.format(messageFormat, field));
	}

	public String getField() {
		return field;
	}
	
}
