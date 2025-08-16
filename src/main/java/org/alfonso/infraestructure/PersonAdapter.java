package org.alfonso.infraestructure;

import org.alfonso.domain.Dni;
import org.alfonso.domain.Name;
import org.alfonso.domain.Person;
import org.alfonso.domain.Surname;
import org.alfonso.infraestructure.spring.PersonEntity;
import org.alfonso.infraestructure.spring.PersonResource;

public class PersonAdapter
{
    public Person toDomain(PersonResource personResource)
    {
        Name name = new Name(personResource.getName());
        Surname surname = new Surname(personResource.getSurname());
        Dni dni = new Dni(personResource.getDni());

        return new Person(name,surname,dni);
    }

    public PersonEntity toPersonEntity (Person person)
    {
        String name = person.getName().getValue();
        String surname = person.getSurname().getValue();
        String dni = person.getDni().getValue();

        return new PersonEntity(name,surname,dni);
    }

    public Person toDomain(PersonEntity personEntity)
    {
        Name name = new Name(personEntity.getName());
        Surname surname = new Surname(personEntity.getSurname());
        Dni dni = new Dni(personEntity.getDni());

        return new Person(name,surname,dni);
    }

    public PersonResource toPersonResource (Person person)
    {
        String name = person.getName().getValue();
        String surname = person.getSurname().getValue();
        String dni = person.getDni().getValue();

        return new PersonResource(name,surname,dni);
    }



}
