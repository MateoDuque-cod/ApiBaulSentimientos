package com.sistemalocal.baul_de_los_sentimientos.security.configurations.exceptions;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class ErrorResponse {

    private String error;
    private String detalles;
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    public ErrorResponse(String error, String detalles) {
        this.error = error;
        this.detalles = detalles;
        this.timestamp = LocalDateTime.now();
    }

}
