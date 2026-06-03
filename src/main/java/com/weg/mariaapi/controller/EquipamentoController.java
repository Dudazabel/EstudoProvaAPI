package com.weg.mariaapi.controller;

import com.weg.mariaapi.dto.equipamento.EquipamentoRequestDTO;
import com.weg.mariaapi.dto.equipamento.EquipamentoResponseDTO;
import com.weg.mariaapi.service.EquipamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipamento")
@RequiredArgsConstructor
public class EquipamentoController {

    private final EquipamentoService service;

    @PostMapping
    public ResponseEntity<EquipamentoResponseDTO> criarEquipamento(@Valid @RequestBody EquipamentoRequestDTO equipamento){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criarEquipamento(equipamento));
    }

    @GetMapping
    public ResponseEntity<List<EquipamentoResponseDTO>> listarEquipamento(){
        return ResponseEntity.ok(service.listarEquipamentos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipamentoResponseDTO> buscarEquipamentoPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarEquipamentoPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipamentoResponseDTO> atualizarEquipamento(@Valid @RequestBody EquipamentoRequestDTO equipamento, @PathVariable Long id){
        return ResponseEntity.ok(service.atualizarEquipamento(id, equipamento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEquipamento(@PathVariable Long id){
        service.deletarEquipamento(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/relatorio")
    public ResponseEntity<List<EquipamentoResponseDTO>> buscarRelatorio(){
        return ResponseEntity.ok(service.buscarRelatorio());
    }
}
