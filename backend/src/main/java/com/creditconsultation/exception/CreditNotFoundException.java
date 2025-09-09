package com.creditconsultation.exception;

public class CreditNotFoundException extends RuntimeException {
    
    public CreditNotFoundException(String message) {
        super(message);
    }
    
    public CreditNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public static CreditNotFoundException forCreditNumber(String creditNumber) {
        return new CreditNotFoundException("Crédito não encontrado para o número: " + creditNumber);
    }
    
    public static CreditNotFoundException forNfseNumber(String nfseNumber) {
        return new CreditNotFoundException("Nenhum crédito encontrado para a NFS-e: " + nfseNumber);
    }
}