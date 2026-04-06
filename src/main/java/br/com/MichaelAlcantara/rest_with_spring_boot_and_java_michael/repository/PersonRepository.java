package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.model.Person;

public interface PersonRepository extends JpaRepository<Person, Long>{

}
