package com.sena.costpro.repositoryes.inventario;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.costpro.models.inventario.Alerta;
import com.sena.costpro.models.inventario.EstadoAlerta;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {

    // Para no crear dos alertas pendientes del mismo insumo
    boolean existsByInsumo_IdInsumoAndEstado(Long idInsumo, EstadoAlerta estado);

    List<Alerta> findByEstado(EstadoAlerta estado);
}