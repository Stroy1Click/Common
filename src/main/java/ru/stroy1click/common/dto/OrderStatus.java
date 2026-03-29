package ru.stroy1click.common.dto;

import lombok.Getter;

@Getter
public enum OrderStatus {
    CREATED("Создан"),
    PAID("Оплачен"),
    SHIPPED("Отправлен"),
    DELIVERED("Доставлен"),
    CANCELLED("Отменён");

    private final String title;

    OrderStatus(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}
