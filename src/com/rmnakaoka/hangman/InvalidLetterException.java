package com.rmnakaoka.hangman;

public class InvalidLetterException extends RuntimeException {
    public InvalidLetterException(String message) {
        super(message);
    }
}
