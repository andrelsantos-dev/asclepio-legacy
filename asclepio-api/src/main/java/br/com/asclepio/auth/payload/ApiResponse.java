package br.com.asclepio.auth.payload;

/**
 * @author andre
 *
 */
public class ApiResponse {
    private Boolean success;
    private Integer code;
    private String message;
    private Object result;

    public ApiResponse(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    
    public ApiResponse(Boolean success, String message, Object result) {
        this.success = success;
        this.message = message;
        this.result = result;
    }
    
    public Integer getCode() {
		return code;
	}

	public void setCode(Integer code) {
		this.code = code;
	}

	public static ApiResponse sucessUpdate(Object result) {
    	return new ApiResponse(true, "Objeto Atualizado com Sucesso", result);
    }
    
    public static ApiResponse sucessCreate(Object result) {
    	return new ApiResponse(true, "Objeto Criado com Sucesso", result);
    }
    
    public static ApiResponse sucessDelete() {
    	return new ApiResponse(true, "Objeto Removido com sucesso", null);
    }
    
    public static ApiResponse sucessGet(Object result) {
    	return new ApiResponse(true, "Objeto consultado com sucesso", result);
    }
    
    public static ApiResponse erroEmptyField(String field) {
    	return new ApiResponse(false, "Campo Obrigatório: "+ field);
    }
    
    public static ApiResponse erro(String message) {
    	return new ApiResponse(false, message);
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

	public Object getResult() {
		return result;
	}

	public void setResult(Object result) {
		this.result = result;
	}
    
}
