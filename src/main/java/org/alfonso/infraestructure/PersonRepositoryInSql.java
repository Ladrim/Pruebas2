package org.alfonso.infraestructure;

import org.alfonso.application.Repository;
import org.alfonso.domain.Dni;
import org.alfonso.domain.Name;
import org.alfonso.domain.Person;
import org.alfonso.domain.Surname;

import java.util.List;
import java.util.Optional;

public class PersonRepositoryInSql implements Repository
{
    private PersonAdapter personAdapter;

    public PersonRepositoryInSql(PersonAdapter personAdapter)
    {
        this.personAdapter = personAdapter;
    }

    @Override
    public void save(Person person) {}

    @Override
    public Optional<Person> findByDni(Dni dni) {
        return Optional.empty();
    }

    @Override
    public List<Person> findByNameSurnameDni(Name name, Surname surname, Dni dni) {return null;}

    @Override
    public void deleteByDni(Dni dni) {}
}
