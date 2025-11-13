package zad1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {
    public int counter = 0;
    public Main(){
        JLabel label = new JLabel("0");
        JButton btn = new JButton("Kliknij");
        setLayout(new FlowLayout());
        add(btn);
        add(label);

        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText(String.valueOf(++counter));
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,200);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Main();
    }
}