package org.jsp.spring.merchant.exception;

import org.jsp.spring.merchant.dto.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

public class MerchantBootAppExceptionHandler extends ResponseEntityExceptionHandler {
@ExceptionHandler(MerchantNotFoundException.class)
public ResponseEntity<ResponseStructure<String>> handleMNFE(MerchantNotFoundException exception){
	ResponseStructure<String> structure=new ResponseStructure<>();
	structure.setData("merc not found");
	structure.setMessage(exception.getMessage());
	structure.setStatusCode(HttpStatus.NOT_FOUND.value());
	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(structure);
}
}
