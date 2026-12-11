package com.verse_systems.verse_identity_service.exception;

public abstract class VerseException extends RuntimeException {

    private final String errorCode;

    protected VerseException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
