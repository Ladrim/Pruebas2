package org.alfonso.infraestructure;

import org.alfonso.application.Repository;
import org.alfonso.domain.Dni;
import org.alfonso.domain.Name;
import org.alfonso.domain.Person;
import org.alfonso.domain.Surname;
import org.alfonso.infraestructure.spring.PersonEntity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class PersonRepositoryInMemory implements Repository
{
    Map<Dni, PersonEntity> personEntities = new HashMap<>();
    PersonAdapter personAdapter;

    public PersonRepositoryInMemory(PersonAdapter personAdapter)
    {
        this.personAdapter = personAdapter;
    }

    @Override
    public void save(Person person)
    {
        PersonEntity personEntity = personAdapter.toPersonEntity(person);
        personEntities.put(person.getDni(),personEntity);
    }

    @Override
    public Optional<Person> findByDni(Dni dni)
    {
        PersonEntity personEntity = personEntities.get(dni);
        Person person = personAdapter.toDomain(personEntity);

        return Optional.ofNullable(person);
    }

    @Override
    public List<Person> findByNameSurnameDni(Name name, Surname surname, Dni dni)
    {
        return  personEntities
            .values()
            .stream()
            .filter(it -> name == null || it.getName().equals(name.getValue()))
            .filter(it -> surname == null || it.getSurname().equals(surname.getValue()))
            .filter(it -> dni == null || it.getDni().equals(dni.getValue()))
            .map(it -> personAdapter.toDomain(it))
            .collect(Collectors.toList());
    }

    @Override
    public void deleteByDni(Dni dni)
    {
       personEntities.remove(dni);
    }

}
