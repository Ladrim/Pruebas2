package org.alfonso.domain;

import lombok.Getter;

@Getter
public class Surname
{
    private final String value;

    public Surname(String value)
    {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
