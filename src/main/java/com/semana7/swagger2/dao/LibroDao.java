package com.semana7.swagger2.dao;

import com.semana7.swagger2.entity.LibroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroDao extends JpaRepository<LibroEntity, Long> {
}
