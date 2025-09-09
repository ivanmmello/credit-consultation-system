package com.creditconsultation.mapper;

import com.creditconsultation.dto.CreditResponseDto;
import com.creditconsultation.entity.Credit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CreditMapper {
    
    CreditMapper INSTANCE = Mappers.getMapper(CreditMapper.class);
    
    @Mapping(source = "numeroCredito", target = "creditNumber")
    @Mapping(source = "numeroNfse", target = "nfseNumber")
    @Mapping(source = "dataConstituicao", target = "constitutionDate")
    @Mapping(source = "valorIssqn", target = "issqnValue")
    @Mapping(source = "tipoCredito", target = "creditType")
    @Mapping(source = "simplesNacional", target = "simpleNational", qualifiedByName = "booleanToString")
    @Mapping(source = "aliquota", target = "aliquot")
    @Mapping(source = "valorFaturado", target = "invoicedValue")
    @Mapping(source = "valorDeducao", target = "deductionValue")
    @Mapping(source = "baseCalculo", target = "calculationBase")
    CreditResponseDto toDto(Credit credit);
    
    List<CreditResponseDto> toDtoList(List<Credit> credits);
    
    @Named("booleanToString")
    default String booleanToString(Boolean value) {
        return value != null && value ? "Sim" : "Não";
    }
}