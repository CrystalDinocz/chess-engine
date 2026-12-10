package org.cyril.Board;

import java.util.ArrayList;
import java.util.List;

public class Moves {
    public static List<Long> getLegalMoves(List<Long> bitboard, int piece_type, boolean white, int piece_position) {
        List<Long> legal_moves = new ArrayList<>();
        if(white) {
            switch (piece_type%6) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    int move_position1 = piece_position + 8;
                    int move_position2 = piece_position + 16;
                    int move_position3 = piece_position + 7;
                    int move_position4 = piece_position + 9;
                    boolean move1_occupied = false;
                    boolean move2_occupied = false;
                    boolean move3_enabled = false;
                    boolean move4_enabled = false;
                    int index = 0;
                    for(long board : bitboard) {
                        if((board&(1L << move_position1)) != 0) {
                            move1_occupied = true;
                            move2_occupied = true;
                        }
                        if((board&(1L << move_position2)) != 0) {
                            move2_occupied = true;
                        }
                        if(index < 6) {
                            index++;
                            continue;
                        }
                        if((board&(1L << move_position3)) != 0) {
                            move3_enabled = true;
                        }
                        if((board&(1L << move_position4)) != 0) {
                            move4_enabled = true;
                        }
                        index++;
                    }
                    if(!move1_occupied) {
                        long board = bitboard.get(5);
                        board &= ~(1L << piece_position);
                        board += 1L << move_position1;
                        legal_moves.add(board);
                    }
                    if(!move2_occupied && piece_position < 16) {
                        long board = bitboard.get(5);
                        board &= ~(1L << piece_position);
                        board += 1L << move_position2;
                        legal_moves.add(board);
                    }
                    if(move3_enabled && (piece_position%8 != 0)) {
                        long board = bitboard.get(5);
                        board &= ~(1L << piece_position);
                        board += 1L << move_position3;
                        legal_moves.add(board);
                    }
                    if(move4_enabled && (piece_position%8 != 7)) {
                        long board = bitboard.get(5);
                        board &= ~(1L << piece_position);
                        board += 1L << move_position4;
                        legal_moves.add(board);
                    }
                    break;
            }
        } else {

        }
        return legal_moves;
    }
}
