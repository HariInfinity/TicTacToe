package tictactoe;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class TicTacToe {
     public static void main(String[] args) {
        Demo dd = new Demo();
    }
}

class Demo extends JFrame {

    JLabel winText;
    int counter;
    JButton buttonL1, buttonL2, buttonL3;
    JButton buttonM1, buttonM2, buttonM3;
    JButton buttonR1, buttonR2, buttonR3;
    JButton buttonRestart;

    public Demo() {
        setSize(405, 600);
        setVisible(true);
        setLayout(null);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowDeactivated(WindowEvent we) {
                super.windowDeactivated(we); //To change body of generated methods, choose Tools | Templates.
                System.exit(0);
            }
        });

        buildUi();
    }

    void buttonClick(JButton b) {
        
        if (b.getText().equals("") && winText.getText().equals("")) {
            if (counter++ % 2 == 0) {
                b.setText("O");
            } else {
                b.setText("X");
            }
        }
//        counter++;

        winCheck();
    }

    private void winCheck() {

//        if (buttonL1.getText().equals("O") && buttonL2.getText().equals("O") && buttonL3.getText().equals("O")) {
//            winText.setText("O is win");
//        }
        if (!buttonL1.getText().isEmpty() && buttonL1.getText().equals(buttonL2.getText()) && buttonL1.getText().equals(buttonL3.getText())) {
            winText.setText(buttonL1.getText() + " is win");
        }
        if (!buttonL3.getText().isEmpty() && buttonL3.getText().equals(buttonM3.getText()) && buttonL3.getText().equals(buttonR3.getText())) {
            winText.setText(buttonL3.getText() + " is win");
        }
        if (!buttonR1.getText().isEmpty() && buttonR1.getText().equals(buttonR2.getText()) && buttonR1.getText().equals(buttonR3.getText())) {
            winText.setText(buttonR1.getText() + " is win");
        }
        if (!buttonL1.getText().isEmpty() && buttonL1.getText().equals(buttonM1.getText()) && buttonL1.getText().equals(buttonR1.getText())) {
            winText.setText(buttonL1.getText() + " is win");
        }
        if (!buttonL1.getText().isEmpty() && buttonL1.getText().equals(buttonM2.getText()) && buttonL1.getText().equals(buttonR3.getText())) {
            winText.setText(buttonL1.getText() + " is win");
        }
        if (!buttonR1.getText().isEmpty() && buttonR1.getText().equals(buttonM2.getText()) && buttonR1.getText().equals(buttonL3.getText())) {
            winText.setText(buttonR1.getText() + " is win");
        }
        if (!buttonM1.getText().isEmpty() && buttonM1.getText().equals(buttonM2.getText()) && buttonM1.getText().equals(buttonM3.getText())) {
            winText.setText(buttonM1.getText() + " is win");
        }
        if (!buttonL2.getText().isEmpty() && buttonL2.getText().equals(buttonM2.getText()) && buttonL2.getText().equals(buttonR2.getText())) {
            winText.setText(buttonL2.getText() + " is win");
        }
        if (!buttonL1.getText().equals("") && !buttonL2.getText().equals("") && !buttonL3.getText().equals("") && !buttonM1.getText().equals("") && !buttonM2.getText().equals("") && !buttonM3.getText().equals("") && !buttonR1.getText().equals("") && !buttonR2.getText().equals("") && !buttonR3.getText().equals("") && winText.getText().equals("")) {
            winText.setText("Draw");
        }
    }

    private void restart() {
        buttonL1.setText("");
        buttonL2.setText("");
        buttonL3.setText("");
        buttonM1.setText("");
        buttonM2.setText("");
        buttonM3.setText("");
        buttonR1.setText("");
        buttonR2.setText("");
        buttonR3.setText("");
        winText.setText("");
    }

    private void buildUi() {
        Font font = new Font("Segoe UI", Font.PLAIN, 30);
        Font buttonFont = new Font("Stencil", Font.BOLD, 100);

        winText = new JLabel("");
        winText.setBounds(0, 385, 400, 100);
        winText.setFont(font);
        winText.setHorizontalAlignment(0);
        add(winText);

        buttonL1 = new JButton();
        buttonL1.setBounds(0, 0, 125, 125);
        buttonL1.addActionListener((ae) -> buttonClick(buttonL1));
        buttonL1.setFont(buttonFont);
        add(buttonL1);

        buttonL2 = new JButton();
        buttonL2.setBounds(0, 130, 125, 125);
        buttonL2.addActionListener((ae) -> buttonClick(buttonL2));
        buttonL2.setFont(buttonFont);
        add(buttonL2);

        buttonL3 = new JButton();
        buttonL3.setBounds(0, 260, 125, 125);
        buttonL3.addActionListener((ae) -> buttonClick(buttonL3));
        buttonL3.setFont(buttonFont);
        add(buttonL3);

        buttonM1 = new JButton();
        buttonM1.setBounds(130, 0, 125, 125);
        buttonM1.addActionListener((ae) -> buttonClick(buttonM1));
        buttonM1.setFont(buttonFont);
        add(buttonM1);

        buttonM2 = new JButton();
        buttonM2.setBounds(130, 130, 125, 125);
        buttonM2.addActionListener((ae) -> buttonClick(buttonM2));
        buttonM2.setFont(buttonFont);
        add(buttonM2);

        buttonM3 = new JButton();
        buttonM3.setBounds(130, 260, 125, 125);
        buttonM3.addActionListener((ae) -> buttonClick(buttonM3));
        buttonM3.setFont(buttonFont);
        add(buttonM3);

        buttonR1 = new JButton();
        buttonR1.setBounds(260, 0, 125, 125);
        buttonR1.addActionListener((ae) -> buttonClick(buttonR1));
        buttonR1.setFont(buttonFont);
        add(buttonR1);

        buttonR2 = new JButton();
        buttonR2.setBounds(260, 130, 125, 125);
        buttonR2.addActionListener((ae) -> buttonClick(buttonR2));
        buttonR2.setFont(buttonFont);
        add(buttonR2);

        buttonR3 = new JButton();
        buttonR3.setBounds(260, 260, 125, 125);
        buttonR3.addActionListener((ae) -> buttonClick(buttonR3));
        buttonR3.setFont(buttonFont);
        add(buttonR3);

        buttonRestart = new JButton("Restart");
        buttonRestart.setBounds(140, 470, 100, 40);
        buttonRestart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                restart();
            }
        });
        
        add(buttonRestart);
    }
}