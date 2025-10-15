/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.herencia.tarea;

/**
 *
 * @author orlan
 */
public class HondaCivic extends AutoMovil {
        protected String motor;
        
        public HondaCivic(int cantidadPuertas, String marca, int año, int numeroFilas, int velocidad, boolean estaEncendido, String motor)
        {
            super(cantidadPuertas, marca, año, numeroFilas, velocidad, estaEncendido);
            this.motor = motor;
            System.out.println("Constructor de HondaCivic");
        }
        
        public String getMotor()
        {
            return motor;
        }
        
        public void setMotor(String motor)
        {
            this.motor = motor;
        }
        
        @Override
        
        public void encender()
        {
            setEstaEncendido(true);
            System.out.println("Brum... Brummm... El carro ha encendido!");
        }
        
        @Override
        
        public void apagar()
        {
            System.out.println("Nos vemos en la proxima... El carro ha sido apagado!");
        }
}
