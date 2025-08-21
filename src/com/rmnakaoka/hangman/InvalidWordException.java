package com.rmnakaoka.hangman;

public class InvalidWordException extends RuntimeException {
  public InvalidWordException(String message) {
    super(message);
  }
}
