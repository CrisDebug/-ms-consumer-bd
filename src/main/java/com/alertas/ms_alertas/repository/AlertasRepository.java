package com.alertas.ms_alertas.repository;

import com.alertas.ms_alertas.model.Alertas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertasRepository extends JpaRepository<Alertas, Long> {
}