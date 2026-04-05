package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.exception;

import java.util.Date;

public record ExceprionResponse(Date timestamp, String message, String details) {

}
