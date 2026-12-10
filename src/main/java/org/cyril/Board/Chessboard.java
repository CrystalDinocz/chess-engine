package org.cyril.Board;

import java.util.Arrays;
import java.util.List;

public class Chessboard {
    //white pieces
    public static long white_king = 0;
    public static long white_queen = 0;
    public static long white_rook = 0;
    public static long white_bishop = 0;
    public static long white_knight = 0;
    public static long white_pawn = 0;
    //black pieces
    public static long black_king = 0;
    public static long black_queen = 0;
    public static long black_rook = 0;
    public static long black_bishop = 0;
    public static long black_knight = 0;
    public static long black_pawn = 0;
    //
    public static List<Long> create(String fen_string) {
        String[] split = fen_string.split(" ");
        System.out.println(Arrays.toString(split));
        int row = 7;
        int column = 0;
        for(char character : split[0].toCharArray()) {
            if(character == '/') {
                row--;
                column = 0;
            } else if (Character.isDigit(character)) {
                column += Integer.parseInt(String.valueOf(character));
            } else {
                int square = (8*row)+column;
                column++;
                placePiece(character, square);
                System.out.println(square + " " + character);
                System.out.println(black_pawn);
            }
        }
        return List.of(white_king, white_queen, white_rook, white_bishop, white_knight, white_pawn, black_king, black_queen, black_rook, black_bishop, black_knight, black_pawn);
    }
    private static void placePiece(char piece, int square) {
        switch (piece) {
            case 'K' -> white_king |= 1L << square;
            case 'Q' -> white_queen |= 1L << square;
            case 'R' -> white_rook |= 1L << square;
            case 'B' -> white_bishop |= 1L << square;
            case 'N' -> white_knight |= 1L << square;
            case 'P' -> white_pawn |= 1L << square;
            case 'k' -> black_king |= 1L << square;
            case 'q' -> black_queen |= 1L << square;
            case 'r' -> black_rook |= 1L << square;
            case 'b' -> black_bishop |= 1L << square;
            case 'n' -> black_knight |= 1L << square;
            case 'p' -> black_pawn |= 1L << square;
        }
    }
}
