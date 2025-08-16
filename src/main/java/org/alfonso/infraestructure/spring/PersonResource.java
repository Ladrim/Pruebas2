package org.alfonso.infraestructure.spring;

import lombok.Getter;

@Getter
public class PersonResource
{
    private final String name;
    private final String surname;
    private final String dni;

    public PersonResource(String name,String surname,String dni)
    {
        this.name = name;
        this.surname = surname;
        this.dni = dni;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getDni() {
        return dni;
    }
}
