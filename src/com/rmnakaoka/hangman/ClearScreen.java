package com.rmnakaoka.hangman;

//Não é um verdadeiro ClearScreen, apenas rola a tela para ocultar a palavra secreta
public class ClearScreen {

    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

}
