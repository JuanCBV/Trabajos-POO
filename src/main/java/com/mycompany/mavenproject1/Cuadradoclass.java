/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author juanc
 */
public class Cuadradoclass {
    public double esqx, esqy, lado;
    
    public Cuadradoclass(double esqx, double esqy,double lado){
        this.esqx=esqx;
        this.esqy=esqy;
        this.lado=lado;
    }
    
    public void impCuadrado(){
        System.out.println("------------------------------------");
        System.out.println("Ejercicio #5");
        System.out.println("Esquina: x= "+esqx+"; y= "+esqy+"; lado= "+lado);
    }
}
