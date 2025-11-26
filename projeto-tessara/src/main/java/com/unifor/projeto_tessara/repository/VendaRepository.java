package com.unifor.projeto_tessara.repository;

import com.unifor.projeto_tessara.entity.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VendaRepository extends JpaRepository<Venda, Long>{
    List<Venda> findByClienteIdOrderByDataHoraDesc(Long clienteId);
    List<Venda> findByStatus(String status);
}
