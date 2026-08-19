package com.example.ss06hw01.dto;

public record TransferResponse(
        String transactionId,
        TransactionStatus status,
        String message
) {
    public enum TransactionStatus {
        SUCCESS,
        FAILED
    }
}
