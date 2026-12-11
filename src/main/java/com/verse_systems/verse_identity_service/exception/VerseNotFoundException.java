package com.verse_systems.verse_identity_service.exception;

public class VerseNotFoundException extends VerseException {

    public VerseNotFoundException(String errorCode, String message) {
        super(errorCode, message);
    }
}
