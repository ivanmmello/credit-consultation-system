package com.creditconsultation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CreditResponseDto {
    @JsonProperty("numeroCredito")
    private String creditNumber;
    
    @JsonProperty("numeroNfse")
    private String nfseNumber;
    
    @JsonProperty("dataConstituicao")
    private LocalDate constitutionDate;
    
    @JsonProperty("valorIssqn")
    private BigDecimal issqnValue;
    
    @JsonProperty("tipoCredito")
    private String creditType;
    
    @JsonProperty("simplesNacional")
    private String simpleNational;
    
    @JsonProperty("aliquota")
    private BigDecimal aliquot;
    
    @JsonProperty("valorFaturado")
    private BigDecimal invoicedValue;
    
    @JsonProperty("valorDeducao")
    private BigDecimal deductionValue;
    
    @JsonProperty("baseCalculo")
    private BigDecimal calculationBase;

    public CreditResponseDto() {}

    public String getCreditNumber() { return creditNumber; }
    public void setCreditNumber(String creditNumber) { this.creditNumber = creditNumber; }

    public String getNfseNumber() { return nfseNumber; }
    public void setNfseNumber(String nfseNumber) { this.nfseNumber = nfseNumber; }

    public LocalDate getConstitutionDate() { return constitutionDate; }
    public void setConstitutionDate(LocalDate constitutionDate) { this.constitutionDate = constitutionDate; }

    public BigDecimal getIssqnValue() { return issqnValue; }
    public void setIssqnValue(BigDecimal issqnValue) { this.issqnValue = issqnValue; }

    public String getCreditType() { return creditType; }
    public void setCreditType(String creditType) { this.creditType = creditType; }

    public String getSimpleNational() { return simpleNational; }
    public void setSimpleNational(String simpleNational) { this.simpleNational = simpleNational; }

    public BigDecimal getAliquot() { return aliquot; }
    public void setAliquot(BigDecimal aliquot) { this.aliquot = aliquot; }

    public BigDecimal getInvoicedValue() { return invoicedValue; }
    public void setInvoicedValue(BigDecimal invoicedValue) { this.invoicedValue = invoicedValue; }

    public BigDecimal getDeductionValue() { return deductionValue; }
    public void setDeductionValue(BigDecimal deductionValue) { this.deductionValue = deductionValue; }

    public BigDecimal getCalculationBase() { return calculationBase; }
    public void setCalculationBase(BigDecimal calculationBase) { this.calculationBase = calculationBase; }
}