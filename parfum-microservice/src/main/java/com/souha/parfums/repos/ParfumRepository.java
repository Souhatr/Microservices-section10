package com.souha.parfums.repos;

import com.souha.parfums.entities.Parfum;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParfumRepository extends JpaRepository<Parfum,Long> {
}
