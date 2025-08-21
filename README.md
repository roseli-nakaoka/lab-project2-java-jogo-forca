# Hangman Game

O projeto consiste na criação de um jogo da forca utilizando Java como linguagem de programação, com foco no uso de conceitos de Programação Orientada a Objetos (POO). 
Este projeto é parte integrante do Laboratório de Projeto do Bootcamp DIO/NTT DATA - Java e IA para Iniciantes.

## Descrição

Desenvolvido em ambiente console, o jogo inclui a estrutura completa de um jogo tradicional da forca. O jogo consiste na definição da palavra oculta, na montagem gráfica simplificada da forca e da interação com o usuário por meio de menus e entradas de dados.


## Estrutura do Projeto

```
hangman/
├── README.md
└── src
    └── com
        └── rmnakaoka
            └── hangman
                ├── ClearScreen.java
                ├── GameStatus.java
                ├── HangmanArt.java
                ├── HangmanGame.java
                ├── HangmanGameApp.java
                ├── InvalidLetterException.java
                └── InvalidWordException.java

```


## 🎮 Como funciona
- O jogador pode escolher no Menu do Jogo:
  - Jogar Forca com palavra secreta aleatória (ecolhida randomicamente de uma lista de palavras)
  - Jogar Forca escolhendo a palavra (a palavra pode ser passada como argumento, ou o usuário entra com a palavra secreta via console)
- O jogador deve tentar adivinhar a palavra, letra por letra.
- O jogo termina quando:
  - O jogador adivinha todas as letras corretamente (Vitória 🎉).
  - O jogador erra 7 vezes (Derrota ❌).

## 🚫 Restrições de entrada
- Apenas letras **A–Z** são aceitas como entrada.
- Não são aceitos acentos (`á, é, ç, ã...`) nem caracteres especiais (`@, #, !, etc.`).
- Espaços em branco não são suportados.

## ▶️ Executando o projeto

A partir da raiz do projeto (hangman/):

1. Compile o código-fonte:

   ```bash
   javac -d out/production/hangman src/com/rmnakaoka/hangman/*.java
   ```

2. Execute o programa:

   ```bash
   java -cp out/production/hangman com.rmnakaoka.hangman.HangmanGameApp
   ```

## 📂 Estrutura do projeto

O projeto contém as seguintes classes principais:

- `HangmanGameApp.java` → Classe principal com o método `main()`.
- `HangmanGame.java` → Lógica do jogo.
- `HangmanArt.java` → ASCII art da forca.
- `ClearScreen.java` → Simulação de limpar a tela no terminal (rola a tela).
- `GameStatus.java` → Enum para status do jogo.
- `InvalidLetterException.java` → Exceção para letra inválida.
- `InvalidWordException.java` → Exceção para palavra inválida.



## ✨ Melhorias futuras
- Suporte a palavras compostas (com espaço).
- Suporte a acentos e caracteres especiais.
- Interface gráfica simples.

---
👩‍💻 Desenvolvido para fins de estudo em Java.
