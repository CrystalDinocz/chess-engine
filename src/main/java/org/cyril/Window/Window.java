package org.cyril.Window;

import org.cyril.Board.Chessboard;
import org.cyril.Board.Moves;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.List;

public class Window {

    static JFrame frame = new JFrame("ChessEngine");
    JTextField fen_string_input = new JTextField();
    JButton evaluate_button = new JButton("Run");
    private void addListener(JButton button) {
        button.addActionListener(actionEvent -> {
            String fen_string = fen_string_input.getText();
            List<Long> bitboard = Chessboard.create(fen_string);
            System.out.println(Moves.getLegalMoves(bitboard, 5, true, 8));
        });
    }
    public void open() {
        fen_string_input.setVisible(true);
        fen_string_input.setBounds(10,10,400,40);
        fen_string_input.setBackground(Color.GRAY);
        fen_string_input.setBorder(new LineBorder(Color.DARK_GRAY,3,false));
        fen_string_input.setForeground(Color.BLACK);
        fen_string_input.setFont(new Font("Ariel", Font.BOLD, 30));
        evaluate_button.setBounds(460, 10, 100, 40);
        evaluate_button.setFont(new Font("Arial", Font.BOLD, 30));
        evaluate_button.setFocusable(false);
        addListener(evaluate_button);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(29, 32, 34));
        frame.setSize(1936, 1056);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.add(fen_string_input);
        frame.add(evaluate_button);
    }
}
