/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author juanc
 */
public class Rectanguloclass {
    public double esqx, esqy, l1,l2;
    
    public Rectanguloclass(double esqx, double esqy,double l1,double l2){
        this.esqx=esqx;
        this.esqy=esqy;
        this.l1=l1;
        this.l2=l2;
    }
    
    public void impRec(){
        System.out.println("------------------------------------");
        System.out.println("Ejercicio #4");
        System.out.println("Esquina: x= "+esqx+"; y= "+esqy+"; lado #1= "+l1+" Lado #2= "+l2);
    }
}
