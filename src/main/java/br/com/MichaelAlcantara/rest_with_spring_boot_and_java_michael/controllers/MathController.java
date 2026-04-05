package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.controllers;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

	@RequestMapping("/sum/{numberOne}/{numberTwo}")
	public Double sum(@PathVariable("numberOne") String numberOne,@PathVariable("numberTwo") String numberTwo) throws Exception {
		if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new IllegalAccessException();
		return converteToDouble(numberOne) + converteToDouble(numberTwo);
	}

	private Double converteToDouble(String numberOne) {
		return 0D;
	}

	private boolean isNumeric(String number) {
		return false;
	}

}
