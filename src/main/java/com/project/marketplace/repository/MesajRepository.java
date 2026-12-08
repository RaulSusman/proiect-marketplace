package com.project.marketplace.repository;

import com.project.marketplace.model.Mesaj;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MesajRepository extends JpaRepository<Mesaj, Long> {
    List<Mesaj> findByAnuntIdOrderByDataTrimiteriiAsc(Long anuntId);

    void deleteByAnuntId(Long anuntId);
}
