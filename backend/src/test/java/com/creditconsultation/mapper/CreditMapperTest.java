package com.creditconsultation.mapper;

import com.creditconsultation.dto.CreditResponseDto;
import com.creditconsultation.entity.Credit;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CreditMapperTest {

    @Autowired
    private CreditMapper creditMapper;

    private Credit credit;

    @BeforeEach
    void setUp() {
        credit = new Credit();
        credit.setId(1L);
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
    }

    @Test
    void toDto_ShouldMapCreditToCreditResponseDto() {
        CreditResponseDto dto = creditMapper.toDto(credit);

        assertNotNull(dto);
        assertEquals("123456", dto.getCreditNumber());
        assertEquals("7891011", dto.getNfseNumber());
        assertEquals(LocalDate.of(2024, 2, 25), dto.getConstitutionDate());
        assertEquals(new BigDecimal("1500.75"), dto.getIssqnValue());
        assertEquals("ISSQN", dto.getCreditType());
        assertEquals("Sim", dto.getSimpleNational());
        assertEquals(new BigDecimal("5.0"), dto.getAliquot());
        assertEquals(new BigDecimal("30000.00"), dto.getInvoicedValue());
        assertEquals(new BigDecimal("5000.00"), dto.getDeductionValue());
        assertEquals(new BigDecimal("25000.00"), dto.getCalculationBase());
    }

    @Test
    void toDto_ShouldMapFalseToNao() {
        credit.setSimplesNacional(false);
        CreditResponseDto dto = creditMapper.toDto(credit);

        assertEquals("Não", dto.getSimpleNational());
    }

    @Test
    void toDto_ShouldMapNullToNao() {
        credit.setSimplesNacional(null);
        CreditResponseDto dto = creditMapper.toDto(credit);

        assertEquals("Não", dto.getSimpleNational());
    }

    @Test
    void toDtoList_ShouldMapListOfCreditsToListOfDtos() {
        Credit credit2 = new Credit();
        credit2.setNumeroCredito("789012");
        credit2.setNumeroNfse("7891011");
        credit2.setDataConstituicao(LocalDate.of(2024, 2, 26));
        credit2.setValorIssqn(new BigDecimal("1200.50"));
        credit2.setTipoCredito("ISSQN");
        credit2.setSimplesNacional(false);
        credit2.setAliquota(new BigDecimal("4.5"));
        credit2.setValorFaturado(new BigDecimal("25000.00"));
        credit2.setValorDeducao(new BigDecimal("4000.00"));
        credit2.setBaseCalculo(new BigDecimal("21000.00"));

        List<Credit> credits = Arrays.asList(credit, credit2);
        List<CreditResponseDto> dtos = creditMapper.toDtoList(credits);

        assertNotNull(dtos);
        assertEquals(2, dtos.size());
        assertEquals("123456", dtos.get(0).getCreditNumber());
        assertEquals("789012", dtos.get(1).getCreditNumber());
        assertEquals("Sim", dtos.get(0).getSimpleNational());
        assertEquals("Não", dtos.get(1).getSimpleNational());
    }

    @Test
    void booleanToString_ShouldReturnSimForTrue() {
        String result = creditMapper.booleanToString(true);
        assertEquals("Sim", result);
    }

    @Test
    void booleanToString_ShouldReturnNaoForFalse() {
        String result = creditMapper.booleanToString(false);
        assertEquals("Não", result);
    }

    @Test
    void booleanToString_ShouldReturnNaoForNull() {
        String result = creditMapper.booleanToString(null);
        assertEquals("Não", result);
    }
}