package zad2;

import javax.swing.*;
import java.awt.event.*;

public class Main extends JFrame {
    public Main(){
        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        textArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                textArea.setText(textArea.getText()+"Mysz: kliknięcie w "+e.getX()+" "+e.getY()+"\n");
            }
        });
        textArea.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {

            }

            @Override
            public void keyPressed(KeyEvent e) {
                textArea.setText(textArea.getText()+"Klawisz: Wpisano: "+e.getKeyChar()+"\n");
            }

            @Override
            public void keyReleased(KeyEvent e) {

            }
        });

        this.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {

            }

            @Override
            public void windowClosing(WindowEvent e) {
                int wynik = JOptionPane.showConfirmDialog(
                        Main.this,
                        "Czy na pewno chcesz zamknąć okno?",
                        "Potwierdzenie",
                        JOptionPane.YES_NO_OPTION
                );

                if (wynik == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }

            @Override
            public void windowClosed(WindowEvent e) {
            }

            @Override
            public void windowIconified(WindowEvent e) {

            }

            @Override
            public void windowDeiconified(WindowEvent e) {

            }

            @Override
            public void windowActivated(WindowEvent e) {

            }

            @Override
            public void windowDeactivated(WindowEvent e) {

            }
        });

        setSize(600,400);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }
}
