package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.controllers;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.exception.UnsopportedMathOperationException;

@RestController
@RequestMapping("/math")
public class MathController {

	@RequestMapping("/sum/{numberOne}/{numberTwo}")
	public Double sum(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return converteToDouble(numberOne) + converteToDouble(numberTwo);
	}

	private Double converteToDouble(String strNumber) throws IllegalAccessException {
		if(strNumber == null || strNumber.isEmpty()) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		}
		String number = strNumber.replace(",", ".");
		return Double.parseDouble(number);
	}

	private boolean isNumeric(String strNumber) {
		if(strNumber == null || strNumber.isEmpty()) {
			return false;
		}
		String number = strNumber.replace(",", ".");
		return number.matches("[-+]?[0-9]*\\.?[0-9]+");
	}
	
	@RequestMapping("/subtraction/{numberOne}/{numberTwo}")
	public Double subtraction(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return converteToDouble(numberOne) - converteToDouble(numberTwo);
	}
	
	@RequestMapping("/multiplication/{numberOne}/{numberTwo}")
	public Double multiplication(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return converteToDouble(numberOne) * converteToDouble(numberTwo);
	}
	
	@RequestMapping("/division/{numberOne}/{numberTwo}")
	public Double division(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return converteToDouble(numberOne) / converteToDouble(numberTwo);
	}
	
	@RequestMapping("/mean/{numberOne}/{numberTwo}")
	public Double mean(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!isNumeric(numberOne) || !isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return (converteToDouble(numberOne) + converteToDouble(numberTwo)) / 2;
	}
	
	@RequestMapping("/squareRoot/{numberOne}")
	public Double squareRoot(@PathVariable("numberOne") String numberOne) throws Exception {
		if(!isNumeric(numberOne)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return Math.sqrt(converteToDouble(numberOne));
	}

}
