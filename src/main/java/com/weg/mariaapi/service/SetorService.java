package com.weg.mariaapi.service;

import com.weg.mariaapi.dto.equipamento.EquipamentoResponseDTO;
import com.weg.mariaapi.dto.setor.SetorRequestDTO;
import com.weg.mariaapi.dto.setor.SetorResponseDTO;
import com.weg.mariaapi.entity.Equipamento;
import com.weg.mariaapi.entity.Setor;
import com.weg.mariaapi.mapper.EquipamentoMapper;
import com.weg.mariaapi.mapper.SetorMapper;
import com.weg.mariaapi.repository.EquipamentoRepositoy;
import com.weg.mariaapi.repository.SetorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SetorService {

    private final SetorRepository repository;
    private final EquipamentoRepositoy equipamentoRepositoy;
    private final SetorMapper mapper;
    private final EquipamentoMapper equipamentoMapper;

    public SetorResponseDTO criarSetor(SetorRequestDTO setor){
        Setor setorSalvo = mapper.toEntity(setor);
        return mapper.toDTO(repository.save(setorSalvo));
    }

    public List<SetorResponseDTO> listarSetor(){
        return mapper.toDTOList(repository.findAll());
    }

    public SetorResponseDTO buscarSetorPorId(Long id){
        return mapper.toDTO(repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Setor não encontrado!")));
    }

    public List<EquipamentoResponseDTO> buscarEquipamentosPorId(Long id){
        return equipamentoMapper.toDTOList(equipamentoRepositoy.findBySetorId(id));
    }

    public SetorResponseDTO atualizarSetor(Long id, SetorRequestDTO setor){
        Setor setorSalvo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Setor não encontrado!"));
        setorSalvo.setNome(setor.nome());
        return mapper.toDTO(repository.save(setorSalvo));
    }

    public void deletarSetor(Long id){
        repository.deleteById(id);
    }
}
