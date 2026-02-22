package ru.stroy1click.common.command;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SendEmailCommand {

    private Integer code;

    private String firstName;

    private String lastName;

    private String email;
}
