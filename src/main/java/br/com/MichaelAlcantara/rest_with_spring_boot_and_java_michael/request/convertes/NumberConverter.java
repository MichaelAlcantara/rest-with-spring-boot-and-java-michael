package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.request.convertes;

import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.exception.UnsopportedMathOperationException;

public class NumberConverter {

	public static Double converteToDouble(String strNumber) throws IllegalAccessException {
		if (strNumber == null || strNumber.isEmpty()) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		}
		String number = strNumber.replace(",", ".");
		return Double.parseDouble(number);
	}

	public static boolean isNumeric(String strNumber) {
		if (strNumber == null || strNumber.isEmpty()) {
			return false;
		}
		String number = strNumber.replace(",", ".");
		return number.matches("[-+]?[0-9]*\\.?[0-9]+");
	}

}
