package com.creditconsultation.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.WebRequest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    @InjectMocks
    private GlobalExceptionHandler globalExceptionHandler;

    @Mock
    private WebRequest webRequest;

    @Test
    void handleCreditNotFoundException_ShouldReturnNotFoundResponse() {
        when(webRequest.getDescription(false)).thenReturn("uri=/api/creditos/123");
        CreditNotFoundException exception = new CreditNotFoundException("Credit not found");

        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response = 
            globalExceptionHandler.handleCreditNotFoundException(exception, webRequest);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(404, response.getBody().getStatus());
        assertEquals("Crédito não encontrado", response.getBody().getError());
        assertEquals("Credit not found", response.getBody().getMessage());
        assertEquals("uri=/api/creditos/123", response.getBody().getPath());
        assertNotNull(response.getBody().getTimestamp());
    }

    @Test
    void handleGlobalException_ShouldReturnInternalServerErrorResponse() {
        when(webRequest.getDescription(false)).thenReturn("uri=/api/creditos");
        Exception exception = new RuntimeException("Unexpected error");

        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response = 
            globalExceptionHandler.handleGlobalException(exception, webRequest);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(500, response.getBody().getStatus());
        assertEquals("Erro interno do servidor", response.getBody().getError());
        assertEquals("Ocorreu um erro inesperado. Tente novamente mais tarde.", response.getBody().getMessage());
        assertEquals("uri=/api/creditos", response.getBody().getPath());
        assertNotNull(response.getBody().getTimestamp());
    }

    @Test
    void errorResponse_ShouldCreateWithAllFields() {
        GlobalExceptionHandler.ErrorResponse errorResponse = new GlobalExceptionHandler.ErrorResponse(
            404, "Not Found", "Message", "/path", java.time.LocalDateTime.now()
        );

        assertEquals(404, errorResponse.getStatus());
        assertEquals("Not Found", errorResponse.getError());
        assertEquals("Message", errorResponse.getMessage());
        assertEquals("/path", errorResponse.getPath());
        assertNotNull(errorResponse.getTimestamp());
    }
}