package org.alfonso.domain;

import lombok.Getter;

@Getter
public class Dni
{
    private final String value;

    public Dni(String value)
    {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
