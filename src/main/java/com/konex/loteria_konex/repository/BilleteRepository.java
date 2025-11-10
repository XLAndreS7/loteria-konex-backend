package com.konex.loteria_konex.repository;


import com.konex.loteria_konex.entity.Billete;
import com.konex.loteria_konex.entity.EstadoBillete;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BilleteRepository extends JpaRepository<Billete, Long> {
    List<Billete> findBySorteoIdAndEstado(Long sorteoId, EstadoBillete estado);
    List<Billete> findByClienteId(Long clienteId);
}

