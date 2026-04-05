package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class UnsopportedMathOperationException extends RuntimeException{
	public UnsopportedMathOperationException(String message) {
		super(message);
	}
}
