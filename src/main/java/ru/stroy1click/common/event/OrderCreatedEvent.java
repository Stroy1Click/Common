package ru.stroy1click.common.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.stroy1click.common.dto.LegalForm;
import ru.stroy1click.common.dto.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreatedEvent {

    private Long id;

    private String legalName;

    private LegalForm legalForm;

    private String notes;

    private String deliveryAddress;

    private String inn;

    private String kpp;

    private OrderStatus orderStatus;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private List<OrderItemEvent> orderItems;

    private String contactName;

    private String contactPhone;

    private String contactEmail;

    private Long userId;
}
