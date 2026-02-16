/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.juegogato;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author mendo
 */
public class JuegoGato extends JFrame implements ActionListener {

    private JButton[][] botones = new JButton[3][3];
    private boolean turnoX = true;
    private JLabel estado;

    public JuegoGato() {
        setTitle("Juego del Gato");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel tablero = new JPanel(new GridLayout(3, 3));
        Font fuente = new Font("Arial", Font.BOLD, 60);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j] = new JButton("");
                botones[i][j].setFont(fuente);
                botones[i][j].addActionListener(this);
                tablero.add(botones[i][j]);
            }
        }

        estado = new JLabel("Turno: X", SwingConstants.CENTER);
        estado.setFont(new Font("Arial", Font.BOLD, 20));

        JButton reiniciar = new JButton("Reiniciar");
        reiniciar.addActionListener(e -> reiniciarJuego());

        add(estado, BorderLayout.NORTH);
        add(tablero, BorderLayout.CENTER);
        add(reiniciar, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton boton = (JButton) e.getSource();

        if (!boton.getText().equals("")) return;

        boton.setText(turnoX ? "X" : "O");

        if (hayGanador()) {
            estado.setText("Ganó: " + (turnoX ? "X" : "O"));
            desactivarBotones();
            return;
        }

        if (tableroLleno()) {
            estado.setText("Empate");
            return;
        }

        turnoX = !turnoX;
        estado.setText("Turno: " + (turnoX ? "X" : "O"));
    }

    private boolean hayGanador() {
        String s = turnoX ? "X" : "O";

        for (int i = 0; i < 3; i++) {
            if (botones[i][0].getText().equals(s) &&
                botones[i][1].getText().equals(s) &&
                botones[i][2].getText().equals(s)) return true;

            if (botones[0][i].getText().equals(s) &&
                botones[1][i].getText().equals(s) &&
                botones[2][i].getText().equals(s)) return true;
        }

        return (botones[0][0].getText().equals(s) &&
                botones[1][1].getText().equals(s) &&
                botones[2][2].getText().equals(s)) ||
               (botones[0][2].getText().equals(s) &&
                botones[1][1].getText().equals(s) &&
                botones[2][0].getText().equals(s));
    }

    private boolean tableroLleno() {
        for (var fila : botones)
            for (var b : fila)
                if (b.getText().equals("")) return false;
        return true;
    }

    private void desactivarBotones() {
        for (var fila : botones)
            for (var b : fila)
                b.setEnabled(false);
    }

    private void reiniciarJuego() {
        turnoX = true;
        estado.setText("Turno: X");
        for (var fila : botones)
            for (var b : fila) {
                b.setText("");
                b.setEnabled(true);
            }
    }

    public static void main(String[] args) {
        new JuegoGato();
    }
}