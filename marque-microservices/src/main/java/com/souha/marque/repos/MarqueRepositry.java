package com.souha.marque.repos;

import com.souha.marque.entities.Marque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarqueRepositry extends JpaRepository<Marque,Long> {
    Marque findByMarqCode(String code);
}
