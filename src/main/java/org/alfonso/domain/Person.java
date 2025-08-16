package org.alfonso.domain;


import lombok.Getter;

@Getter
public class Person
{
    private final Name name;
    private final Surname surname;
    private final Dni dni;

    public Person(Name name, Surname surname, Dni dni)
    {
        this.name = name;
        this.surname = surname;
        this.dni = dni;
    }

    public Name getName() {
        return name;
    }

    public Surname getSurname() {
        return surname;
    }

    public Dni getDni() {
        return dni;
    }
}
