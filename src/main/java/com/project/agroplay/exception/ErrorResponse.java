package com.project.agroplay.exception;

import java.time.Instant;

public record ErrorResponse(int status, String erro, String mensagem, Instant timestamp) {
}
