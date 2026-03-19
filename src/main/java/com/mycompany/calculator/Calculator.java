/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculator;

/**
 *
 * @author HI OWNER
 */
public class Calculator {
    
    private double firstOperand;
    private String operator;
    
    //setting the first operand from user input//
    public void setFirstOperand(double number){
    firstOperand = number;
    }
    //setting the opertator from user input//
    public void setOperator(String op){
    operator = op;
    }
    //setting the seccond operand from user input and performing calculations//
    public double calculate(double secondOperand){
    switch (operator){
        case "+":
            return firstOperand + secondOperand;
        case "-":
            return firstOperand - secondOperand;
        case "*":
            return firstOperand * secondOperand;
        case "/":
            if(secondOperand == 0){
             return Double.NaN;
            }
            return firstOperand / secondOperand;
            
        default: return 0;
                
    
    
    }
    
    }
    
      
        
 public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> new CalculatorFrame().setVisible(true));
}
    

}
