package org.alfonso.infraestructure;

import org.alfonso.application.PersonUseCase;
import org.springframework.context.annotation.Bean;

public class BeanCreator
{
    @Bean
    public Controller controller(PersonUseCase personUseCase,PersonAdapter personAdapter)
    {
        return new Controller(personAdapter,personUseCase);
    }

    @Bean
    public PersonAdapter personAdapter()
    {
        return  new PersonAdapter();
    }

    @Bean
    public PersonRepositoryInMemory repositoryInMemory(PersonAdapter personAdapter)
    {
        return new PersonRepositoryInMemory(personAdapter);
    }

    @Bean
    public PersonRepositoryInSql personRepositoryInSql(PersonAdapter personAdapter)
    {
        return new PersonRepositoryInSql(personAdapter);
    }

    @Bean
    public PersonUseCase personUseCase(PersonRepositoryInMemory repositoryInMemory)
    {
        return new PersonUseCase(repositoryInMemory);
    }

}
