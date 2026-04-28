package com.bn.springsecurity.repository;

import com.bn.springsecurity.models.ProdutoModels;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepositorio extends JpaRepository<ProdutoModels, Long> {
}
