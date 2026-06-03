package com.weg.mariaapi.repository;

import com.weg.mariaapi.entity.Equipamento;
import com.weg.mariaapi.entity.Setor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SetorRepository extends JpaRepository<Setor, Long> {

}
