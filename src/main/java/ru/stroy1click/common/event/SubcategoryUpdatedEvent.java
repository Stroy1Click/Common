package ru.stroy1click.common.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SubcategoryUpdatedEvent {

    private Integer id;

    private String title;

    private String image;
}
