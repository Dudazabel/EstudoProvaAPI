package com.weg.mariaapi.dto.setor;

import jakarta.validation.constraints.NotBlank;

public record SetorRequestDTO(
        @NotBlank
        String nome
) {
}
