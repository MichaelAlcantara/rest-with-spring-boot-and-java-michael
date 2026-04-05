package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.controllers;

import org.springframework.boot.autoconfigure.task.TaskExecutionProperties.Simple;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.exception.UnsopportedMathOperationException;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.math.SimpleMath;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.request.convertes.NumberConverter;

@RestController
@RequestMapping("/math")
public class MathController {
	
	SimpleMath simple = new SimpleMath();

	@RequestMapping("/sum/{numberOne}/{numberTwo}")
	public Double sum(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return simple.sum(NumberConverter.converteToDouble(numberOne), NumberConverter.converteToDouble(numberTwo));
	}

	@RequestMapping("/subtraction/{numberOne}/{numberTwo}")
	public Double subtraction(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return simple.subtraction(NumberConverter.converteToDouble(numberOne), NumberConverter.converteToDouble(numberTwo));
	}
	
	@RequestMapping("/multiplication/{numberOne}/{numberTwo}")
	public Double multiplication(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return simple.multiplication(NumberConverter.converteToDouble(numberOne), NumberConverter.converteToDouble(numberTwo));
	}
	
	@RequestMapping("/division/{numberOne}/{numberTwo}")
	public Double division(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return simple.division(NumberConverter.converteToDouble(numberOne), NumberConverter.converteToDouble(numberTwo));
	}
	
	@RequestMapping("/mean/{numberOne}/{numberTwo}")
	public Double mean(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return simple.mean(NumberConverter.converteToDouble(numberOne), NumberConverter.converteToDouble(numberTwo));
	}
	
	@RequestMapping("/squareRoot/{numberOne}")
	public Double squareRoot(@PathVariable("numberOne") String numberOne) throws Exception {
		if(!NumberConverter.isNumeric(numberOne)) {
			throw new UnsopportedMathOperationException("Please set a numeric value!");
		} 
		return simple.squareRoot(NumberConverter.converteToDouble(numberOne));
	}

}
