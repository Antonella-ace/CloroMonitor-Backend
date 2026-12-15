package com.example.cloroapi;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicionRepository extends JpaRepository<Medicion, Long> {
    List<Medicion> findAllByOrderByIdDesc();
}