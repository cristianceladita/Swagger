package com.semana7.swagger2.dao;

import com.semana7.swagger2.entity.EditorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EditorDao extends JpaRepository<EditorEntity,Long> {
}
