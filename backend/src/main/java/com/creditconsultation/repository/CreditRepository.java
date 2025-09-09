package com.creditconsultation.repository;

import com.creditconsultation.entity.Credit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CreditRepository extends JpaRepository<Credit, Long> {
    
    @Query("SELECT c FROM Credit c WHERE c.numeroNfse = :numeroNfse ORDER BY c.dataConstituicao DESC")
    List<Credit> findByNumeroNfse(@Param("numeroNfse") String numeroNfse);
    
    @Query("SELECT c FROM Credit c WHERE c.numeroCredito = :numeroCredito")
    Optional<Credit> findByNumeroCredito(@Param("numeroCredito") String numeroCredito);
    
    @Query("SELECT COUNT(c) > 0 FROM Credit c WHERE c.numeroCredito = :numeroCredito")
    boolean existsByNumeroCredito(@Param("numeroCredito") String numeroCredito);
    
    @Query("SELECT COUNT(c) FROM Credit c WHERE c.numeroNfse = :numeroNfse")
    long countByNumeroNfse(@Param("numeroNfse") String numeroNfse);
}