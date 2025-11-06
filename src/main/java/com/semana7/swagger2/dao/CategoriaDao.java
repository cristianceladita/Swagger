package com.semana7.swagger2.dao;

import com.semana7.swagger2.entity.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaDao extends JpaRepository<CategoriaEntity,Long> {
}
