package org.jsp.spring.merchant.exception;

public class IdNotFoundException  extends RuntimeException{
	@Override
	public String getMessage() {
		return "Invalid Id";
	}
}

