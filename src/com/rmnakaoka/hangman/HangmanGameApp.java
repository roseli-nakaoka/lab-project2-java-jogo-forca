package com.rmnakaoka.hangman;

import java.util.Random;
import java.util.Scanner;

public class HangmanGameApp {

    private static final String[] WORD_BANK = {
            "JAVA", "PROGRAMACAO", "COMPUTADOR", "DESENVOLVEDOR", "ALGORITMO"
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== MENU - JOGO DA FORCA ===");
            System.out.println("1. Jogar Forca (palavra aleatória)");
            System.out.println("2. Jogar Forca (informar palavra)");
            System.out.println("3. Sair");
            System.out.print("Escolha: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> playWithRandomWord(scanner);
                case "2" -> playWithCustomWord(scanner, args);
                case "3" -> {
                    System.out.println("Saindo... Até logo!");
                    running = false;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
        scanner.close();
    }

    private static void playWithRandomWord(Scanner scanner) {
        String word = WORD_BANK[new Random().nextInt(WORD_BANK.length)];
        play(scanner, word);
    }

    private static void playWithCustomWord(Scanner scanner, String[] args) {
        String word;

        if (args.length > 0) {
            word = args[0]; // pega a palavra passada no IntelliJ
        } else {
            System.out.print("Digite a palavra secreta (somente letras de A a Z, sem acentos): ");
            word = scanner.nextLine().trim();
        }

        try {
            validateWord(word);
            play(scanner, word.toUpperCase());
        } catch (InvalidWordException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void play(Scanner scanner, String secret) {
        HangmanGame game = new HangmanGame(secret);
        ClearScreen.clearScreen();

        while (game.getStatus() == GameStatus.IN_PROGRESS) {
            System.out.println(HangmanArt.HANGMAN_ART[game.getErrors()]);
            System.out.println("Palavra: " + game.getMaskedWord());
            System.out.println("Letras testadas: " + formatSet(game.getGuessedLetters()));
            System.out.println("Erros : " + game.getErrors());
            System.out.println("Tentativas Restantes: " + (HangmanArt.HANGMAN_ART.length - 1 - game.getErrors()));

            System.out.print("Digite uma letra: ");
            String input = scanner.nextLine().trim();

            try {
                char guess = validateLetter(input);
                if (game.getGuessedLetters().contains(guess)) {
                    System.out.println("Você já tentou a letra '" + guess + "'. Tente outra.\n");
                    continue;
                }

                boolean correct = game.guess(guess);
                System.out.println(correct ? "Acertou!\n" : "Letra errada!\n");

            } catch (InvalidLetterException e) {
                System.out.println("Erro: " + e.getMessage() + "\n");
            }
        }

        // Final do jogo
        System.out.println(HangmanArt.HANGMAN_ART[game.getErrors()]);
        if (game.getStatus() == GameStatus.WON) {
            System.out.println("Você ganhou! A palavra era: " + game.getWordToGuess());
        } else {
            System.out.println("Você perdeu! A palavra era: " + game.getWordToGuess());
        }
    }

    // 🔹 Agora só aceita letras de A a Z
    private static char validateLetter(String input) throws InvalidLetterException {
        if (input.length() != 1) {
            throw new InvalidLetterException("Digite apenas uma letra de A a Z.");
        }
        char ch = Character.toUpperCase(input.charAt(0));
        if (ch < 'A' || ch > 'Z') {
            throw new InvalidLetterException("Digite apenas letras de A a Z (sem acentos).");
        }
        return ch;
    }

    // 🔹 Palavra secreta só pode conter letras de A a Z
    private static void validateWord(String word) throws InvalidWordException {
        if (word.isEmpty()) {
            throw new InvalidWordException("Palavra secreta não pode ser vazia.");
        }
        if (!word.matches("[A-Za-z]+")) {
            throw new InvalidWordException("Palavra deve conter apenas letras de A a Z (sem acentos).");
        }
    }

    private static String formatSet(Iterable<Character> chars) {
        StringBuilder sb = new StringBuilder();
        for (Character c : chars) {
            if (!sb.isEmpty()) sb.append(' ');
            sb.append(c);
        }
        return sb.toString();
    }

}
