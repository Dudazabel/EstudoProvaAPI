package com.weg.mariaapi.mapper;

import com.weg.mariaapi.dto.setor.SetorRequestDTO;
import com.weg.mariaapi.dto.setor.SetorResponseDTO;
import com.weg.mariaapi.entity.Setor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SetorMapper {

    public Setor toEntity(SetorRequestDTO setor){
        return new Setor(setor.nome());
    }

    public SetorResponseDTO toDTO(Setor setor){
        return new SetorResponseDTO(
                setor.getId(),
                setor.getNome());
    }

    public List<SetorResponseDTO> toDTOList(List<Setor> setores){
        return setores
                .stream()
                .map(this::toDTO)
                .toList();
    }
}
