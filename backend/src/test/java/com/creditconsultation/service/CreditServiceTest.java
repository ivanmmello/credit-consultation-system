package com.creditconsultation.service;

import com.creditconsultation.dto.CreditResponseDto;
import com.creditconsultation.entity.Credit;
import com.creditconsultation.exception.CreditNotFoundException;
import com.creditconsultation.mapper.CreditMapper;
import com.creditconsultation.messaging.CreditConsultationPublisher;
import com.creditconsultation.repository.CreditRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreditServiceTest {

    @Mock
    private CreditRepository creditRepository;

    @Mock
    private CreditConsultationPublisher publisher;

    @Mock
    private CreditMapper creditMapper;

    @InjectMocks
    private CreditService creditService;

    private Credit credit;
    private CreditResponseDto creditDto;

    @BeforeEach
    void setUp() {
        credit = new Credit();
        credit.setNumeroCredito("123456");
        credit.setNumeroNfse("7891011");
        credit.setDataConstituicao(LocalDate.of(2024, 2, 25));
        credit.setValorIssqn(new BigDecimal("1500.75"));
        credit.setTipoCredito("ISSQN");
        credit.setSimplesNacional(true);
        credit.setAliquota(new BigDecimal("5.0"));
        credit.setValorFaturado(new BigDecimal("30000.00"));
        credit.setValorDeducao(new BigDecimal("5000.00"));
        credit.setBaseCalculo(new BigDecimal("25000.00"));
        
        creditDto = new CreditResponseDto();
        creditDto.setCreditNumber("123456");
        creditDto.setNfseNumber("7891011");
        creditDto.setConstitutionDate(LocalDate.of(2024, 2, 25));
        creditDto.setIssqnValue(new BigDecimal("1500.75"));
        creditDto.setCreditType("ISSQN");
        creditDto.setSimpleNational("Sim");
        creditDto.setAliquot(new BigDecimal("5.0"));
        creditDto.setInvoicedValue(new BigDecimal("30000.00"));
        creditDto.setDeductionValue(new BigDecimal("5000.00"));
        creditDto.setCalculationBase(new BigDecimal("25000.00"));
    }

    @Test
    void findCreditsByNfseNumber_ShouldReturnCredits_WhenCreditsExist() {
        // Given
        when(creditRepository.findByNumeroNfse("7891011")).thenReturn(Arrays.asList(credit));
        when(creditMapper.toDtoList(Arrays.asList(credit))).thenReturn(Arrays.asList(creditDto));

        // When
        List<CreditResponseDto> result = creditService.findCreditsByNfseNumber("7891011");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("123456", result.get(0).getCreditNumber());
        assertEquals("Sim", result.get(0).getSimpleNational());
        
        verify(publisher).publishConsultationEvent("NFSE_CONSULTATION", "7891011");
        verify(creditRepository).findByNumeroNfse("7891011");
        verify(creditMapper).toDtoList(Arrays.asList(credit));
    }

    @Test
    void findCreditsByNfseNumber_ShouldThrowException_WhenNoCreditsFound() {
        // Given
        when(creditRepository.findByNumeroNfse("999999")).thenReturn(Collections.emptyList());

        // When & Then
        CreditNotFoundException exception = assertThrows(
            CreditNotFoundException.class,
            () -> creditService.findCreditsByNfseNumber("999999")
        );
        
        assertEquals("Nenhum crédito encontrado para a NFS-e: 999999", exception.getMessage());
        verify(publisher).publishConsultationEvent("NFSE_CONSULTATION", "999999");
        verify(creditRepository).findByNumeroNfse("999999");
    }

    @Test
    void findCreditByCreditNumber_ShouldReturnCredit_WhenCreditExists() {
        // Given
        when(creditRepository.findByNumeroCredito("123456")).thenReturn(Optional.of(credit));
        when(creditMapper.toDto(credit)).thenReturn(creditDto);

        // When
        CreditResponseDto result = creditService.findCreditByCreditNumber("123456");

        // Then
        assertNotNull(result);
        assertEquals("123456", result.getCreditNumber());
        assertEquals("Sim", result.getSimpleNational());
        
        verify(publisher).publishConsultationEvent("CREDIT_CONSULTATION", "123456");
        verify(creditRepository).findByNumeroCredito("123456");
        verify(creditMapper).toDto(credit);
    }

    @Test
    void findCreditByCreditNumber_ShouldThrowException_WhenCreditNotFound() {
        // Given
        when(creditRepository.findByNumeroCredito("999999")).thenReturn(Optional.empty());

        // When & Then
        CreditNotFoundException exception = assertThrows(
            CreditNotFoundException.class,
            () -> creditService.findCreditByCreditNumber("999999")
        );
        
        assertEquals("Crédito não encontrado para o número: 999999", exception.getMessage());
        verify(publisher).publishConsultationEvent("CREDIT_CONSULTATION", "999999");
        verify(creditRepository).findByNumeroCredito("999999");
    }

    @Test
    void existsCreditByNumber_ShouldReturnTrue_WhenCreditExists() {
        // Given
        when(creditRepository.existsByNumeroCredito("123456")).thenReturn(true);

        // When
        boolean result = creditService.existsCreditByNumber("123456");

        // Then
        assertTrue(result);
        verify(creditRepository).existsByNumeroCredito("123456");
    }

    @Test
    void countCreditsByNfseNumber_ShouldReturnCount() {
        // Given
        when(creditRepository.countByNumeroNfse("7891011")).thenReturn(2L);

        // When
        long result = creditService.countCreditsByNfseNumber("7891011");

        // Then
        assertEquals(2L, result);
        verify(creditRepository).countByNumeroNfse("7891011");
    }

    @Test
    void findCreditsByNfseNumber_ShouldThrowException_WhenNfseNumberIsEmpty() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> creditService.findCreditsByNfseNumber("")
        );
        
        assertEquals("Número da NFS-e não pode ser vazio", exception.getMessage());
    }

    @Test
    void findCreditByCreditNumber_ShouldThrowException_WhenCreditNumberIsEmpty() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> creditService.findCreditByCreditNumber("")
        );
        
        assertEquals("Número do crédito não pode ser vazio", exception.getMessage());
    }
}