package org.example.adventures.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    private String message;
    private int status;
    private String traceId;
    private long timestamp;

    public ErrorResponse(String message, int status, String traceId) {
        this.message = message;
        this.status = status;
        this.traceId = traceId;
        this.timestamp = System.currentTimeMillis();
    }
}