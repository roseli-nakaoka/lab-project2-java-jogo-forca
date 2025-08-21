package com.rmnakaoka.hangman;

import java.util.*;

public class HangmanGame {
    private static final int MAX_ERRORS = HangmanArt.HANGMAN_ART.length - 1; // 6 erros (7 estágios)

    private final String wordToGuess;                 // palavra alvo (UPPERCASE)
    private final Set<Character> correctLetters;      // letras acertadas (ordem de tentativa)
    private final Set<Character> wrongLetters;        // letras erradas (ordem de tentativa)
    private final Set<Character> guessedLetters;      // todas as tentadas (ordem de tentativa)
    private int errors;                               // quantidade de erros

    public HangmanGame(String wordToGuess) {
        if (wordToGuess == null || wordToGuess.isBlank()) {
            throw new IllegalArgumentException("A palavra secreta está vazia.");
        }
        this.wordToGuess = wordToGuess.toUpperCase();
        this.correctLetters = new LinkedHashSet<>();
        this.wrongLetters   = new LinkedHashSet<>();
        this.guessedLetters = new LinkedHashSet<>();
        this.errors = 0;
    }

    // Tenta uma letra. Retorna true se a letra pertence à palavra, false caso contrário.
    // Letras repetidas não alteram o estado.
    public boolean guess(char letter) throws InvalidLetterException {
        if (!Character.isLetter(letter)) {
            throw new InvalidLetterException("Letra inválida: " + letter);
        }
        letter = Character.toUpperCase(letter);
        if (!Character.isLetter(letter)) return false;

        // não penaliza repetição
        if (guessedLetters.contains(letter)) {
            // já tentada; mantém o retorno coerente: se a letra pertence, retorna true; senão false
            return wordToGuess.indexOf(letter) >= 0;
        }

        guessedLetters.add(letter);

        if (wordToGuess.indexOf(letter) >= 0) {
            correctLetters.add(letter);
            return true;
        } else {
            wrongLetters.add(letter);
            errors++;
            return false;
        }
    }

    // Exibe a palavra com underscores e espaços: "J _ V A" */
    public String getMaskedWord() {
        StringBuilder sb = new StringBuilder();
        for (char c : wordToGuess.toCharArray()) {
            if (correctLetters.contains(c)) {
                sb.append(c).append(' ');
            } else {
                sb.append("_ ");
            }
        }
        return sb.toString().trim();
    }

    public int getErrors() {
        return errors;
    }

    public String getWordToGuess() {
        return wordToGuess;
    }

    // Letras erradas, em ordem de tentativa */
    public Set<Character> getWrongLetters() {
        return Collections.unmodifiableSet(wrongLetters);
    }

    // Todas as letras testadas (certas e erradas), em ordem de tentativa */
    public Set<Character> getGuessedLetters() {
        return Collections.unmodifiableSet(guessedLetters);
    }

    public GameStatus getStatus() {
        if (errors >= MAX_ERRORS) return GameStatus.LOST;

        // venceu se todas as letras da palavra já foram acertadas
        for (char c : wordToGuess.toCharArray()) {
            if (!correctLetters.contains(c)) return GameStatus.IN_PROGRESS;
        }
        return GameStatus.WON;
    }
}