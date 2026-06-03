package com.weg.mariaapi.mapper;

import com.weg.mariaapi.dto.equipamento.EquipamentoRequestDTO;
import com.weg.mariaapi.dto.equipamento.EquipamentoResponseDTO;
import com.weg.mariaapi.dto.setor.SetorResponseDTO;
import com.weg.mariaapi.entity.Equipamento;
import com.weg.mariaapi.entity.Setor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EquipamentoMapper {

    public Equipamento toEntity(EquipamentoRequestDTO equipamento){
        return new Equipamento(
                equipamento.nome(),
                equipamento.descricao(),
                equipamento.patrimonio(),
                new Setor(equipamento.setorId()));
    }

    public EquipamentoResponseDTO toDTO(Equipamento equipamento){
        return new EquipamentoResponseDTO(
                equipamento.getId(),
                equipamento.getNome(),
                equipamento.getDescricao(),
                equipamento.getPatrimonio(),
                equipamento.getDataCadastro(),
                new SetorResponseDTO(equipamento.getSetor().getId(), equipamento.getSetor().getNome())
        );
    }

    public List<EquipamentoResponseDTO> toDTOList(List<Equipamento> equipamentos){
        return equipamentos
                .stream()
                .map(this::toDTO)
                .toList();
    }
}
