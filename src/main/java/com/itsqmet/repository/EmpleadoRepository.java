package com.itsqmet.repository;

import com.itsqmet.entity.Empleados;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleados, Long> {
}