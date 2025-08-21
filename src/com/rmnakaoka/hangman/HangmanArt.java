package com.rmnakaoka.hangman;

public class HangmanArt {

    public static final String[] HANGMAN_ART = {
            // Stage 0
            """
          _______
         |/      
         |      
         |      
         |       
         |      
        _|___
        """,
            // Stage 1
            """
          _______
         |/     |
         |      
         |      
         |       
         |      
        _|___
        """,
            // Stage 2
            """
          _______
         |/     |
         |      @
         |      
         |       
         |      
        _|___
        """,
            // Stage 3
            """
          _______
         |/     |
         |      @
         |      #
         |       
         |      
        _|___
        """,
            // Stage 4
            """
          _______
         |/     |
         |      @
         |     /#
         |       
         |      
        _|___
        """,
            // Stage 5
            """
          _______
         |/     |
         |      @
         |     /#\\
         |       
         |      
        _|___
        """,
            // Stage 6
            """
          _______
         |/     |
         |      @
         |     /#\\
         |     / 
         |      
        _|___
        """,
            // Stage 7
            """
          _______
         |/     |
         |      @
         |     /#\\
         |     / \\
         |      
        _|___
        """
    };

}