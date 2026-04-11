package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.controllers;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.data.dto.v1.PersonDTO;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.data.dto.v2.PersonDTOV2;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.services.PersonService;

@RestController
@RequestMapping("/api/person/v1")
public class PersonController {
	
	@Autowired
	private PersonService service;
	
	@GetMapping(value = "/{id}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_ATOM_XML_VALUE, MediaType.APPLICATION_YAML_VALUE})
	public PersonDTO findById(@PathVariable("id") String id) {
		var person = service.findByid(id);
		person.setBirthDay(new Date());
		person.setPhoneNumber("+55 01 01234-5678");
		return person;
	}
	
	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public List<PersonDTO> findAll() {
		return service.findAll();
	}
	
	@PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public PersonDTO create(@RequestBody PersonDTO PersonDTO) {
		return service.create(PersonDTO);
	}
	
	@PutMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public PersonDTO update(@RequestBody PersonDTO PersonDTO) {
		return service.update(PersonDTO);
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") String id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
	
	@PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE, value = "/v2")
	public PersonDTOV2 create(@RequestBody PersonDTOV2 PersonDTO) {
		return service.createV2(PersonDTO);
	}
	
}
