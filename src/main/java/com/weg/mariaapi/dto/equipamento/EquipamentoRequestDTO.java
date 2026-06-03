package com.weg.mariaapi.dto.equipamento;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EquipamentoRequestDTO(
        @NotBlank
        String nome,
        @NotBlank
        String descricao,
        @NotBlank
        String patrimonio,
        @NotNull
        Long setorId
) {
}
