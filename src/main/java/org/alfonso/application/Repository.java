package org.alfonso.application;

import org.alfonso.domain.Dni;
import org.alfonso.domain.Name;
import org.alfonso.domain.Person;
import org.alfonso.domain.Surname;

import java.util.List;
import java.util.Optional;

public interface Repository
{
    public void save(Person person);

    public Optional<Person> findByDni (Dni dni);

    public List<Person> findByNameSurnameDni(Name name, Surname surname,Dni dni);

    public void deleteByDni(Dni dni);
}
