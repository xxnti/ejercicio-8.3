/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figuras;

import javax.swing.*;
import java.awt.event.*;

public class VentanaFiguras extends JFrame implements ActionListener {

    private final JLabel labelFigura;
    private final JComboBox<String> comboFiguras;

    private final JLabel labelDato1;
    private final JLabel labelDato2;
    private final JLabel labelDato3;

    private final JTextField campoDato1;
    private final JTextField campoDato2;
    private final JTextField campoDato3;

    private final JButton botonCalcular;

    private final JLabel labelArea;
    private final JLabel labelVolumen;

    public VentanaFiguras() {

        setTitle("Figuras Geometricas");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        labelFigura = new JLabel("Seleccione una figura:");
        labelFigura.setBounds(30, 30, 200, 30);
        add(labelFigura);

        comboFiguras = new JComboBox<>();
        comboFiguras.addItem("Esfera");
        comboFiguras.addItem("Cilindro");
        comboFiguras.addItem("Piramide");
        comboFiguras.setBounds(220, 30, 150, 30);
        comboFiguras.addActionListener(this);
        add(comboFiguras);

        labelDato1 = new JLabel("Radio:");
        labelDato1.setBounds(30, 90, 150, 30);
        add(labelDato1);

        campoDato1 = new JTextField();
        campoDato1.setBounds(180, 90, 150, 30);
        add(campoDato1);

        labelDato2 = new JLabel("");
        labelDato2.setBounds(30, 140, 150, 30);
        add(labelDato2);

        campoDato2 = new JTextField();
        campoDato2.setBounds(180, 140, 150, 30);
        add(campoDato2);

        labelDato3 = new JLabel("");
        labelDato3.setBounds(30, 190, 150, 30);
        add(labelDato3);

        campoDato3 = new JTextField();
        campoDato3.setBounds(180, 190, 150, 30);
        add(campoDato3);

        botonCalcular = new JButton("Calcular");
        botonCalcular.setBounds(180, 240, 120, 40);
        botonCalcular.addActionListener(this);
        add(botonCalcular);

        labelArea = new JLabel("Area:");
        labelArea.setBounds(30, 310, 400, 30);
        add(labelArea);

        labelVolumen = new JLabel("Volumen:");
        labelVolumen.setBounds(30, 340, 400, 30);
        add(labelVolumen);

        actualizarCampos();
    }

    private void actualizarCampos() {

        String figura = comboFiguras.getSelectedItem().toString();

        if (figura.equals("Esfera")) {

            labelDato1.setText("Radio:");

            labelDato2.setText("");
            labelDato3.setText("");

            campoDato2.setVisible(false);
            campoDato3.setVisible(false);

        } else if (figura.equals("Cilindro")) {

            labelDato1.setText("Radio:");
            labelDato2.setText("Altura:");

            campoDato2.setVisible(true);

            labelDato3.setText("");
            campoDato3.setVisible(false);

        } else {

            labelDato1.setText("Base:");
            labelDato2.setText("Altura:");
            labelDato3.setText("Apotema:");

            campoDato2.setVisible(true);
            campoDato3.setVisible(true);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == comboFiguras) {
            actualizarCampos();
        }

        if (e.getSource() == botonCalcular) {

            try {

                String figura = comboFiguras.getSelectedItem().toString();

                Figura objetoFigura;

                if (figura.equals("Esfera")) {

                    double radio = Double.parseDouble(campoDato1.getText());

                    objetoFigura = new Esfera(radio);

                } else if (figura.equals("Cilindro")) {

                    double radio = Double.parseDouble(campoDato1.getText());
                    double altura = Double.parseDouble(campoDato2.getText());

                    objetoFigura = new Cilindro(radio, altura);

                } else {

                    double base = Double.parseDouble(campoDato1.getText());
                    double altura = Double.parseDouble(campoDato2.getText());
                    double apotema = Double.parseDouble(campoDato3.getText());

                    objetoFigura = new Piramide(base, altura, apotema);
                }

                labelArea.setText("Area: " + objetoFigura.calcularArea());

                labelVolumen.setText("Volumen: " + objetoFigura.calcularVolumen());

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese valores numericos validos",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}