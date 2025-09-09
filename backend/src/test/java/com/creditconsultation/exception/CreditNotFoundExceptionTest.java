package com.creditconsultation.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreditNotFoundExceptionTest {

    @Test
    void constructor_ShouldCreateExceptionWithMessage() {
        String message = "Test message";
        CreditNotFoundException exception = new CreditNotFoundException(message);
        
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_ShouldCreateExceptionWithMessageAndCause() {
        String message = "Test message";
        Throwable cause = new RuntimeException("Cause");
        CreditNotFoundException exception = new CreditNotFoundException(message, cause);
        
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void forCreditNumber_ShouldCreateExceptionWithFormattedMessage() {
        String creditNumber = "123456";
        CreditNotFoundException exception = CreditNotFoundException.forCreditNumber(creditNumber);
        
        assertEquals("Crédito não encontrado para o número: 123456", exception.getMessage());
    }

    @Test
    void forNfseNumber_ShouldCreateExceptionWithFormattedMessage() {
        String nfseNumber = "789012";
        CreditNotFoundException exception = CreditNotFoundException.forNfseNumber(nfseNumber);
        
        assertEquals("Nenhum crédito encontrado para a NFS-e: 789012", exception.getMessage());
    }
}