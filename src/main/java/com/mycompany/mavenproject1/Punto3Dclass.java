/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author juanc
 */
public class Punto3Dclass {
    public double x,y,z;
    
    public Punto3Dclass(double x, double y, double z) {
        this.x=x;
        this.y=y;
        this.z=z;
    }
    
    public void impPunto3D(){
        System.out.println("------------------------------------");
        System.out.println("Ejercicio #6");
        System.out.println("x= "+x+"; y= "+y+"; z= "+z);
    }
}
