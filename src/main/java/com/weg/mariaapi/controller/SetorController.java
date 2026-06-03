package com.weg.mariaapi.controller;

import com.weg.mariaapi.dto.equipamento.EquipamentoResponseDTO;
import com.weg.mariaapi.dto.setor.SetorRequestDTO;
import com.weg.mariaapi.dto.setor.SetorResponseDTO;
import com.weg.mariaapi.service.SetorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/setor")
@RequiredArgsConstructor
public class SetorController {

    private final SetorService service;

    @PostMapping
    public ResponseEntity<SetorResponseDTO> criarSetor(@Valid @RequestBody SetorRequestDTO setor){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criarSetor(setor));
    }

    @GetMapping
    public ResponseEntity<List<SetorResponseDTO>> listarSetor(){
        return ResponseEntity.ok(service.listarSetor());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> buscarSetorPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarSetorPorId(id));
    }

    @GetMapping("/setorId/{setorId}")
    public ResponseEntity<List<EquipamentoResponseDTO>> listarEquipamentoIdSetor(@PathVariable Long setorId){
        return ResponseEntity.ok(service.buscarEquipamentosPorId(setorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> atualizarSetor(@Valid @RequestBody SetorRequestDTO setor, @PathVariable Long id){
        return ResponseEntity.ok(service.atualizarSetor(id, setor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarSetor(@PathVariable Long id){
        service.deletarSetor(id);
        return ResponseEntity.noContent().build();
    }
}
