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
public class OrderItemEvent {

    private Long id;

    private Integer productId;

    private String productTitle;

    private BigDecimal price;

    private Integer quantity;

    private Unit unit;
}
