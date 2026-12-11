package com.verse_systems.verse_identity_service.exception;

public class VerseConflictException extends VerseException {

    public VerseConflictException(String errorCode, String message) {
        super(errorCode, message);
    }
}
