package com.creditconsultation.service;

import com.creditconsultation.dto.CreditResponseDto;
import com.creditconsultation.entity.Credit;
import com.creditconsultation.exception.CreditNotFoundException;
import com.creditconsultation.mapper.CreditMapper;
import com.creditconsultation.messaging.CreditConsultationPublisher;
import com.creditconsultation.repository.CreditRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CreditService {
    
    private static final Logger logger = LoggerFactory.getLogger(CreditService.class);
    
    private final CreditRepository creditRepository;
    private final CreditConsultationPublisher publisher;
    private final CreditMapper creditMapper;
    
    public CreditService(CreditRepository creditRepository, 
                        CreditConsultationPublisher publisher,
                        CreditMapper creditMapper) {
        this.creditRepository = creditRepository;
        this.publisher = publisher;
        this.creditMapper = creditMapper;
    }

    @Cacheable(value = "creditsByNfse", key = "#nfseNumber")
    public List<CreditResponseDto> findCreditsByNfseNumber(String nfseNumber) {
        validateNfseNumber(nfseNumber);
        
        logger.info("Buscando créditos para NFS-e: {}", nfseNumber);
        
        publisher.publishConsultationEvent("NFSE_CONSULTATION", nfseNumber);
        
        List<Credit> credits = creditRepository.findByNumeroNfse(nfseNumber);
        
        if (credits.isEmpty()) {
            logger.warn("Nenhum crédito encontrado para NFS-e: {}", nfseNumber);
            throw CreditNotFoundException.forNfseNumber(nfseNumber);
        }
        
        logger.info("Encontrados {} créditos para NFS-e: {}", credits.size(), nfseNumber);
        return creditMapper.toDtoList(credits);
    }

    @Cacheable(value = "creditByNumber", key = "#creditNumber")
    public CreditResponseDto findCreditByCreditNumber(String creditNumber) {
        validateCreditNumber(creditNumber);
        
        logger.info("Buscando crédito número: {}", creditNumber);
        
        publisher.publishConsultationEvent("CREDIT_CONSULTATION", creditNumber);
        
        Credit credit = creditRepository.findByNumeroCredito(creditNumber)
                .orElseThrow(() -> {
                    logger.warn("Crédito não encontrado: {}", creditNumber);
                    return CreditNotFoundException.forCreditNumber(creditNumber);
                });
        
        logger.info("Crédito encontrado: {}", creditNumber);
        return creditMapper.toDto(credit);
    }
    
    public boolean existsCreditByNumber(String creditNumber) {
        validateCreditNumber(creditNumber);
        return creditRepository.existsByNumeroCredito(creditNumber);
    }
    
    public long countCreditsByNfseNumber(String nfseNumber) {
        validateNfseNumber(nfseNumber);
        return creditRepository.countByNumeroNfse(nfseNumber);
    }
    
    private void validateNfseNumber(String nfseNumber) {
        if (!StringUtils.hasText(nfseNumber)) {
            throw new IllegalArgumentException("Número da NFS-e não pode ser vazio");
        }
        if (nfseNumber.trim().length() > 50) {
            throw new IllegalArgumentException("Número da NFS-e não pode ter mais de 50 caracteres");
        }
    }
    
    private void validateCreditNumber(String creditNumber) {
        if (!StringUtils.hasText(creditNumber)) {
            throw new IllegalArgumentException("Número do crédito não pode ser vazio");
        }
        if (creditNumber.trim().length() > 50) {
            throw new IllegalArgumentException("Número do crédito não pode ter mais de 50 caracteres");
        }
    }
}