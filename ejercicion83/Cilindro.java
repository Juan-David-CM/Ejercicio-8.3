/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicion83;

public class Cilindro extends FiguraGeometrica {
    private double radio;
    private double altura;
    
    
    public double calcularVolumen() {
        double volumen = Math.PI * altura * Math.pow(radio, 2);
        return volumen;
    }

    public double calcularSuperficie() {
        double áreaLadoA = 2 * Math.PI * radio * altura;
        double áreaLadoB = 2 * Math.PI * Math.pow(radio, 2);
        return áreaLadoA + áreaLadoB;
    }

    public Cilindro(double radio, double altura) {
        this.radio = radio;
        this.altura = altura;
        this.setVolumen(calcularVolumen());
        this.setSuperficie(calcularSuperficie());

    }
}
