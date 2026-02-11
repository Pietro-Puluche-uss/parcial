package com.puluche.examenparcialapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.puluche.examenparcialapi.entity.Medicamento;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Integer> {
}