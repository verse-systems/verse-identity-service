package com.verse_systems.verse_identity_service.exception;

public class VerseForbiddenException extends VerseException {

    public VerseForbiddenException(String errorCode, String message) {
        super(errorCode, message);
    }
}
