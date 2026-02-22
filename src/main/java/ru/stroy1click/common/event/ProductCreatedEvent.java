package ru.stroy1click.common.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.stroy1click.common.dto.Unit;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreatedEvent {

    private Integer id;

    private String title;

    private String description;

    private BigDecimal price;

    private Unit unit;

    private Boolean inStock;

    private Integer categoryId;

    private Integer subcategoryId;

    private Integer productTypeId;
}
