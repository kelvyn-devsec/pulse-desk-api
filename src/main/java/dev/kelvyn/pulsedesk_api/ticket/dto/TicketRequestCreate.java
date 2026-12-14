package dev.kelvyn.pulsedesk_api.ticket.dto;

import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TicketRequestCreate {
    @NotBlank(message = "Precisamos de um título")
    @Size(min = 10, max = 100, message = "Precisamos que o título tenha entre 10 e 100 caracteres")
    @Pattern(regexp = "^.*\\S.*$", message = "Precisa de um titulo que tenha pelo menos 1 letra.")
    private String title;

    @NotBlank(message = "Precisamos de uma descrição do problema")
    @Size(min = 50, max = 2000, message = "Precisamos que a descrição tenha entre 50 e 2000 caracteres")
    @Pattern(regexp = "^.*\\S.*$", message = "A descrição não pode conter apenas espaços.")
    private String description;

    @NotNull(message = "Precisamos saber se o problema é crítico")
    private Boolean isCritical;

    @NotNull(message = "O nível de complexidade é obrigatório")
    private TicketComplexityLevel ticketComplexityLevel;

    @NotNull(message = "O customerId é obrigatório")
    private Long customerId;
}