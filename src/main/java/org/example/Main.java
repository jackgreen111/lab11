package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Счетчик нажатий");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel label = new JLabel("Нажатий: 0");
        label.setBounds(100, 50, 100, 30);

        JButton button = new JButton("Нажми меня");
        button.setBounds(80, 100, 140, 30);

        final int[] count = {0};

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                count[0]++;
                label.setText("Нажатий: " + count[0]);
            }
        });

        frame.add(label);
        frame.add(button);

        frame.setVisible(true);
    }
}
