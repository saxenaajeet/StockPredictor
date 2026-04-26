package com.ooline.stockpredictor.common.responses;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ErrorResponse {

    private String message;
    private boolean success;
    private int status;
    private String path;
    private LocalDateTime timestamp;
}