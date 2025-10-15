/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.herencia.tarea;

/**
 *
 * @author orlan
 */
public class Main {
    public static void main(String[] args) {
        AutoMovil hondaAccord = new AutoMovil(4,"Honda",2025,2,0,false);
        HondaCivic typeR = new HondaCivic(4,"Honda",2025,2,0,false,"2.0 VTEC");
        hondaAccord.encender();
        hondaAccord.acelerar(20);
        hondaAccord.frenar(20);
        hondaAccord.apagar();
        typeR.encender();
        typeR.acelerar(40);
        typeR.frenar(40);
        typeR.apagar();
        
    }
}
