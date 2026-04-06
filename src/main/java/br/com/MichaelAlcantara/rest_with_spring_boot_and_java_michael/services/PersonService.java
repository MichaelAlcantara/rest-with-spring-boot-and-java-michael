package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;
import org.w3c.dom.css.Counter;

import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.model.Person;

@Service
public class PersonService {
	
	private final AtomicLong counter = new AtomicLong();
	
	private Logger logger = Logger.getLogger(PersonService.class.getName());
	
	public Person findByid(String id) {
		logger.info("Finding one Person!");
		
		Person person = new Person();
		person.setId(counter.incrementAndGet());
		person.setFirstName("Teste");
		person.setLastName("Primeiro");
		person.setAddress("São Paulo - São Paulo - Brasil");
		person.setGender("Male");
		
		return person;
	}
	
	public List<Person> findAll() {
		logger.info("Finding all Person!");
		
		List<Person> persons = new ArrayList<>(); 
		
		for(int i = 0; i < 8; i++) {
			Person person = mockPerson(i);
			persons.add(person);
		}
		
		return persons;
	}

	private Person mockPerson(int i) {
		Person person = new Person();
		person.setId(counter.incrementAndGet());
		person.setFirstName("Person " + (i + 1));
		person.setLastName("LastName "  + (i + 1));
		person.setAddress("São Paulo - São Paulo - Brasil");
		person.setGender("Male");
		return person;
	}
	
	public Person create(Person person) {
		logger.info("Creating one Person!");
		
		return person;
	}
	
	public Person update(Person person) {
		logger.info("Updating one Person!");
		
		return person;
	}
	
	public void delete(String id) {
		logger.info("Delete one Person!");
	}

}
