package com.weg.mariaapi.repository;

import com.weg.mariaapi.entity.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipamentoRepositoy extends JpaRepository<Equipamento, Long> {

    List<Equipamento> findBySetorId(Long setorId);

    @Query(value = """
            SELECT 
            e.nome AS nomeEquipamento,
            e.patrimonio AS patrimonio,
            S.nome AS nomeSetor
            FROM equipamento e 
            JOIN setor s 
            ON e.setor_id = s.id
            """, nativeQuery = true)
    List<Equipamento> buscarRelatorio();
}
