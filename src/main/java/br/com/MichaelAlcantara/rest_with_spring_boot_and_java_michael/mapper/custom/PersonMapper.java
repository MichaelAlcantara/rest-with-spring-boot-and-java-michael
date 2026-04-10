package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.mapper.custom;

import java.util.Date;

import org.springframework.stereotype.Service;

import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.data.dto.v2.PersonDTOV2;
import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.model.Person;

@Service
public class PersonMapper {
	
	public PersonDTOV2 converterEntityToDTO(Person person) {
		PersonDTOV2 dto = new PersonDTOV2();
		
		dto.setId(person.getId());
		dto.setFirstName(person.getFirstName());
		dto.setLastName(person.getLastName());
		dto.setBirthDay(new Date());
		dto.setAddress(person.getAddress());
		dto.setGender(person.getGender());
		
		return dto ;
	}
	
	public Person converterDTOToEntity(PersonDTOV2 person) {
		Person dto = new Person();
		
		dto.setFirstName(person.getFirstName());
		dto.setAddress(person.getLastName());
		dto.setAddress(person.getAddress());
		dto.setGender(person.getGender());
		
		return dto ;
	}

}
