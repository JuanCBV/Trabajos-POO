/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author juanc
 */
public class Circuloclass {
    public double esqx, esqy, radio;
    
    public Circuloclass(double esqx, double esqy, double radio){
        this.esqx=esqx;
        this.esqy=esqy;
        this.radio=radio;
    }
    
    public void impCirculo(){
        System.out.println("------------------------------------");
        System.out.println("Ejercicio #3");
        System.out.println("Esquina: x= "+esqx+" y= "+esqy+"; Radio= "+radio);
        
    }
    
}
