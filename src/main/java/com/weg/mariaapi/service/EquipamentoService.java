package com.weg.mariaapi.service;

import com.weg.mariaapi.dto.equipamento.EquipamentoRequestDTO;
import com.weg.mariaapi.dto.equipamento.EquipamentoResponseDTO;
import com.weg.mariaapi.entity.Equipamento;
import com.weg.mariaapi.entity.Setor;
import com.weg.mariaapi.mapper.EquipamentoMapper;
import com.weg.mariaapi.repository.EquipamentoRepositoy;
import com.weg.mariaapi.repository.SetorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipamentoService {

    private final EquipamentoRepositoy repository;
    private final SetorRepository setorRepository;
    private final EquipamentoMapper mapper;

    public EquipamentoResponseDTO criarEquipamento(EquipamentoRequestDTO equipamento){
        Equipamento equipamentoSalvo = mapper.toEntity(equipamento);
        equipamentoSalvo.setDataCadastro(LocalDate.now());
        setorRepository.findById(equipamento.setorId())
                .orElseThrow(() -> new RuntimeException("Setor não encontrado!"));
        return mapper.toDTO(repository.save(equipamentoSalvo));
    }

    public List<EquipamentoResponseDTO> listarEquipamentos(){
        return mapper.toDTOList(repository.findAll());
    }

    public EquipamentoResponseDTO buscarEquipamentoPorId(Long id){
        return mapper.toDTO(repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipamento não encontrado!")));
    }

    public EquipamentoResponseDTO atualizarEquipamento(Long id, EquipamentoRequestDTO equipamento){
        Equipamento equipamentoSalvo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipamento não encontrado!"));
        equipamentoSalvo.setNome(equipamento.nome());
        equipamentoSalvo.setDescricao(equipamento.descricao());
        equipamentoSalvo.setPatrimonio(equipamento.patrimonio());
        equipamentoSalvo.setSetor(new Setor(equipamento.setorId()));

        return mapper.toDTO(repository.save(equipamentoSalvo));
    }

    public void deletarEquipamento(Long id){
        repository.deleteById(id);
    }

    public List<EquipamentoResponseDTO> buscarRelatorio(){
        return mapper.toDTOList(repository.buscarRelatorio());
    }
}
