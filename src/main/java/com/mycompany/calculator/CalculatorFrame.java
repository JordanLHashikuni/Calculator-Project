/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculator;
import com.mycompany.calculator.UI.NewJPanel;

public class CalculatorFrame extends javax.swing.JFrame {

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        NewJPanel panel = new NewJPanel();
        getContentPane().add(panel);
        pack();
    }

    public CalculatorFrame() {
        initComponents();
        setVisible(true);
    }
}