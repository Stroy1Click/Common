package ru.stroy1click.common.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductTypeCreatedEvent {

    private Integer id;

    private Integer subcategoryId;

    private String title;

    private String image;
}
