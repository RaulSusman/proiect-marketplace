package com.project.marketplace.repository;

import com.project.marketplace.model.Anunt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnuntRepository extends JpaRepository<Anunt, Long> {
}
