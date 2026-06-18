package com.project.agroplay.repository;

import com.project.agroplay.entity.Produtor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProdutorRepository extends JpaRepository<Produtor, Long> {

    @Override
    @EntityGraph(attributePaths = {"laboratorio", "propriedades"})
    List<Produtor> findAll();

    @Override
    @EntityGraph(attributePaths = {"laboratorio", "propriedades"})
    Optional<Produtor> findById(Long id);
}
