package org.alfonso.application;

import org.alfonso.domain.Dni;
import org.alfonso.domain.Name;
import org.alfonso.domain.Person;
import org.alfonso.domain.Surname;

import java.util.List;

public class PersonUseCase
{
    private final Repository repository;

    public PersonUseCase(Repository repository)
    {
        this.repository = repository;
    }

    public void addPerson(Person person)
    {
        repository.save(person);
    }

    public Person findByDni(Dni dni)
    {
        return repository.findByDni(dni).orElseThrow(() -> new RuntimeException("No se ha encontrado nada"));
    }

    public List<Person> findByNameSurnameDni(Name name, Surname surname,Dni dni)
    {
        return repository.findByNameSurnameDni(name,surname,dni);
    }

    public void deleteByDni(Dni dni)
    {
        repository.deleteByDni(dni);
    }
}
