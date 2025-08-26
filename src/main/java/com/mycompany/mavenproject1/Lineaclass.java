/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author juanc
 */
public class Lineaclass {
    public double p1cx, p1cy, p2cx,p2cy ;
    
    public Lineaclass(double p1cx, double p1cy, double p2cx, double p2cy){
        this.p1cx= p1cx;
        this.p1cy= p1cy;
        
        this.p2cx= p2cx;
        this.p2cy= p2cy;
    }
    public void impLinea(){
        System.out.println("------------------------------------");
        System.out.println("Ejercicio #2");
        System.out.println("Punto #1 - x= "+p1cx+", y= " + p1cy);
        System.out.println("Punto #2 - x= "+p2cx+", y= " + p2cy);

    }
}
