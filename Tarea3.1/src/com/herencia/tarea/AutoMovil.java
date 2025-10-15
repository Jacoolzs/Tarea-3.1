/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.herencia.tarea;

/**
 *
 * @author orlan
 */
public class AutoMovil {
    private int cantidadPuertas;
    private String marca;
    private int año;
    private int numeroFilas;
    private int velocidad;
    private boolean estaEncendido;
    
    public AutoMovil(int cantidadPuertas, String marca, int año, int numeroFilas, int velocidad, boolean estaEncendido)
    {
        this.cantidadPuertas = cantidadPuertas;
        this.marca = marca;
        this.año = año;
        this.numeroFilas = numeroFilas;
        this.velocidad = velocidad;
        this.estaEncendido = estaEncendido;
        
        System.out.println("Constructor de Automovil");
    }
    
    public int getCantidadPuertas()
    {
        return cantidadPuertas;
    }
    
    public void setCantidadPuertas(int cantidadPuertas)
    {
        this.cantidadPuertas = cantidadPuertas;
    }
    
    public String getMarca()
    {
        return this.marca;
    }
    
    public void setMarca(String marca)
    {
        this.marca = marca;
    }
    
    public int getAño()
    {
        return this.año;
    }
    
    public void setAño(int año)
    {
        this.año = año;
    }
    
    public int getNumeroFilas()
    {
        return numeroFilas;
    }
    
    public void setNumeroFilas(int numeroFilas)
    {
        this.numeroFilas = numeroFilas;
    }
    
    public int getVelocidad()
    {
        return this.velocidad;
    }
    
    public void setVelocidad(int velocidad)
    {
         this.velocidad = velocidad;
    }
    
    public boolean getEstaEncendido()
    {
        return this.estaEncendido;
    }
    
    public void setEstaEncendido(boolean estaEncendido)
    {
        this.estaEncendido = estaEncendido;
    }
    
    public void acelerar(int velocidad)
    {
        setVelocidad(velocidad+this.velocidad);
        System.out.println("El carro esta acelerando. La velocidad actual es de: " + this.velocidad);
    }
    
    public void frenar(int velocidad)
    {
        setVelocidad(this.velocidad-velocidad);
        System.out.println("El carro esta frenando. La velocidad actual es de: " + this.velocidad);
    }
    
    public void encender()
    {
        setEstaEncendido(true);
    }
    
    public void apagar()
    {
        setEstaEncendido(false);
    }
}