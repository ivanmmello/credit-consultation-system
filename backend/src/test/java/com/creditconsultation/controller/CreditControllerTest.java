package com.creditconsultation.controller;

import com.creditconsultation.dto.CreditResponseDto;
import com.creditconsultation.exception.CreditNotFoundException;
import com.creditconsultation.service.CreditService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CreditController.class)
class CreditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CreditService creditService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getCreditsByNfseNumber_ShouldReturnCredits_WhenCreditsExist() throws Exception {
        // Given
        CreditResponseDto credit = createCreditResponseDto();
        List<CreditResponseDto> credits = Arrays.asList(credit);
        
        when(creditService.findCreditsByNfseNumber("7891011")).thenReturn(credits);

        // When & Then
        mockMvc.perform(get("/api/creditos/7891011")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].numeroCredito").value("123456"))
                .andExpect(jsonPath("$[0].numeroNfse").value("7891011"))
                .andExpect(jsonPath("$[0].simplesNacional").value("Sim"));
    }

    @Test
    void getCreditsByNfseNumber_ShouldReturnNotFound_WhenNoCreditsExist() throws Exception {
        // Given
        when(creditService.findCreditsByNfseNumber(anyString()))
                .thenThrow(CreditNotFoundException.forNfseNumber("999999"));

        // When & Then
        mockMvc.perform(get("/api/creditos/999999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Crédito não encontrado"));
    }

    @Test
    void getCreditByCreditNumber_ShouldReturnCredit_WhenCreditExists() throws Exception {
        // Given
        CreditResponseDto credit = createCreditResponseDto();
        
        when(creditService.findCreditByCreditNumber("123456")).thenReturn(credit);

        // When & Then
        mockMvc.perform(get("/api/creditos/credito/123456")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.numeroCredito").value("123456"))
                .andExpect(jsonPath("$.numeroNfse").value("7891011"))
                .andExpect(jsonPath("$.simplesNacional").value("Sim"));
    }

    @Test
    void getCreditByCreditNumber_ShouldReturnNotFound_WhenCreditDoesNotExist() throws Exception {
        // Given
        when(creditService.findCreditByCreditNumber(anyString()))
                .thenThrow(CreditNotFoundException.forCreditNumber("999999"));

        // When & Then
        mockMvc.perform(get("/api/creditos/credito/999999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void checkCreditExists_ShouldReturnTrue_WhenCreditExists() throws Exception {
        // Given
        when(creditService.existsCreditByNumber("123456")).thenReturn(true);

        // When & Then
        mockMvc.perform(get("/api/creditos/credito/123456/exists")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    @Test
    void countCreditsByNfseNumber_ShouldReturnCount() throws Exception {
        // Given
        when(creditService.countCreditsByNfseNumber("7891011")).thenReturn(2L);

        // When & Then
        mockMvc.perform(get("/api/creditos/7891011/count")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("2"));
    }

    private CreditResponseDto createCreditResponseDto() {
        CreditResponseDto dto = new CreditResponseDto();
        dto.setCreditNumber("123456");
        dto.setNfseNumber("7891011");
        dto.setConstitutionDate(LocalDate.of(2024, 2, 25));
        dto.setIssqnValue(new BigDecimal("1500.75"));
        dto.setCreditType("ISSQN");
        dto.setSimpleNational("Sim");
        dto.setAliquot(new BigDecimal("5.0"));
        dto.setInvoicedValue(new BigDecimal("30000.00"));
        dto.setDeductionValue(new BigDecimal("5000.00"));
        dto.setCalculationBase(new BigDecimal("25000.00"));
        return dto;
    }
}