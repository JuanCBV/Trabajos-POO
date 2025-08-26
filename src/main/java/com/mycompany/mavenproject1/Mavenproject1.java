/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

/**
 *
 * @author juanc
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        // Crear un objeto de tipo Punto
        Puntoclass p1 = new Puntoclass(0,0);

        // Llamar al método imprimir
        p1.imprimir();
        
        Lineaclass p2 = new Lineaclass(0,0,0,0);
        p2.impLinea();
        
        Circuloclass p3 = new Circuloclass(0,0,10);
        p3.impCirculo();
        
        Rectanguloclass p4 = new Rectanguloclass(0,0,22,20);
        p4.impRec();
        
        Cuadradoclass p5 = new Cuadradoclass(0,0,30);
        p5.impCuadrado();
        
        Punto3Dclass p6 = new Punto3Dclass (1,1,1);
        p6.impPunto3D();
    }
    
}
