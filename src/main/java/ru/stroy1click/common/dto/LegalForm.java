
package ru.stroy1click.common.dto;

import lombok.Getter;

@Getter
public enum LegalForm {

    LLC("ООО"),
    IE("ИП");

    private final String title;

    LegalForm(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}
