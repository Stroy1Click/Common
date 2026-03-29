package ru.stroy1click.common.dto;

import lombok.Getter;

@Getter
public enum Unit {
    PIECE("Штука"),
    KG("Килограмм"),
    GRAM("Грамм"),
    LITER("Литр"),
    ML("Миллилитр"),
    PACK("Упаковка");


    private final String title;

    Unit(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}