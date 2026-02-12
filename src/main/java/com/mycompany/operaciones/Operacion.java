/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.operaciones;


public abstract class Operacion {
    
    protected double a;
    protected double b; 
    
    public Operacion(double a, double b){
        this.a=a;
        this.b=b;
    }
    
    public abstract double calcular();
    public abstract String nombre();
}
