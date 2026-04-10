package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.services;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.data.dto.v1.PersonDTO;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.data.dto.v2.PersonDTOV2;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.exception.ResourceNotFoundException;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.mapper.custom.PersonMapper;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.model.Person;

import static br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.mapper.ObjectMapper.parseListObjects;
import static br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.mapper.ObjectMapper.parseObject;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.repository.PersonRepository;

@Service
public class PersonService {
	
	private final AtomicLong counter = new AtomicLong();
	private Logger logger = Logger.getLogger(PersonService.class.getName());
	
	@Autowired
	PersonRepository repository;
	
	@Autowired
	PersonMapper converter;
	
	public PersonDTO findByid(String id) {
		logger.info("Finding one PersonDTODTO!");
		
		var entity = repository.findById(new Long(id)).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
		return parseObject(entity, PersonDTO.class);
	}
	
	public List<PersonDTO> findAll() {
		logger.info("Finding all PersonDTODTO!");
		
		return parseListObjects(repository.findAll(), PersonDTO.class);
	}

	public PersonDTO create(PersonDTO person) {
		logger.info("Creating one PersonDTO!");
		
		var entity = parseObject(person, Person.class);
		
		return parseObject(repository.save(entity), PersonDTO.class);
	}
	
	public PersonDTO update(PersonDTO person) {
		logger.info("Updating one PersonDTO!");
		
		Person entity = repository.findById(person.getId()).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
		
		entity.setFirstName(person.getFirstName());
		entity.setAddress(person.getLastName());
		entity.setAddress(person.getAddress());
		entity.setGender(person.getGender());
		
		return parseObject(repository.save(entity), PersonDTO.class);
	}
	
	public void delete(String id) {
		logger.info("Delete one PersonDTO!");
		
		Person entity = repository.findById(new Long(id)).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
		
		repository.delete(entity);
	}
	
	public PersonDTOV2 createV2(PersonDTOV2 person) {
		logger.info("Creating one PersonDTO!");
		
		var entity = parseObject(person, Person.class);
		
		return converter.converterEntityToDTO(repository.save(entity));
	}

}
