package org.alfonso.infraestructure;

import org.alfonso.application.PersonUseCase;
import org.alfonso.domain.Dni;
import org.alfonso.domain.Name;
import org.alfonso.domain.Person;
import org.alfonso.domain.Surname;
import org.alfonso.infraestructure.spring.PersonResource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class Controller
{
    private PersonAdapter personAdapter;
    private PersonUseCase personUseCase;

    public Controller(PersonAdapter personAdapter,PersonUseCase personUseCase)
    {
        this.personAdapter = personAdapter;
        this.personUseCase = personUseCase;
    }

    @PostMapping("person/")
    public void addPerson(@RequestBody PersonResource personResource)
    {
        Person person = personAdapter.toDomain(personResource);
        personUseCase.addPerson(person);
    }

    @GetMapping("person/{dni}")
    public PersonResource findByDni(@PathVariable Dni dni)
    {
        Person person = personUseCase.findByDni(dni);
        return personAdapter.toPersonResource(person);
    }

    @GetMapping("person/")
    public List<PersonResource> findByNameSurnameDni(
        @RequestParam(value = "name",required = false ) Name name ,
        @RequestParam(value = "surname",required = false) Surname surname,
        @RequestParam(value = "dni" ,required = false) Dni dni)
    {
       return personUseCase.findByNameSurnameDni(name,surname,dni).stream().map(it-> personAdapter.toPersonResource(it)).collect(Collectors.toList());
    }
}
