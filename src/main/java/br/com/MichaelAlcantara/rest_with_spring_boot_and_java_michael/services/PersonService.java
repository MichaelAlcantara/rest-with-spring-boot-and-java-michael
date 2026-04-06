package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.css.Counter;

import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.exception.ResourceNotFoundException;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.model.Person;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.repository.PersonRepository;

@Service
public class PersonService {
	
	private final AtomicLong counter = new AtomicLong();
	private Logger logger = Logger.getLogger(PersonService.class.getName());
	
	@Autowired
	PersonRepository repository;
	
	public Person findByid(String id) {
		logger.info("Finding one Person!");
		
		return repository.findById(new Long(id)).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
	}
	
	public List<Person> findAll() {
		logger.info("Finding all Person!");
		
		return repository.findAll();
	}

	public Person create(Person person) {
		logger.info("Creating one Person!");
		
		return repository.save(person);
	}
	
	public Person update(Person person) {
		logger.info("Updating one Person!");
		
		Person entity = repository.findById(person.getId()).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
		
		entity.setFirstName(person.getFirstName());
		entity.setAddress(person.getLastName());
		entity.setAddress(person.getAddress());
		entity.setGender(person.getGender());
		
		return repository.save(entity);
	}
	
	public void delete(String id) {
		logger.info("Delete one Person!");
		
		Person entity = repository.findById(new Long(id)).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
		
		repository.delete(entity);
	}

}
