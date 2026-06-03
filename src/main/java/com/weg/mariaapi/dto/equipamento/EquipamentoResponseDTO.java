package com.weg.mariaapi.dto.equipamento;

import com.weg.mariaapi.dto.setor.SetorResponseDTO;

import java.time.LocalDate;

public record EquipamentoResponseDTO(
        Long id,
        String nome,
        String descricao,
        String patrimonio,
        LocalDate dataCriacao,
        SetorResponseDTO setor
) {
}
