/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller1.biblioteca.git;

/**
 *
 * @author Familia
 */
public abstract class  Persona  {
    private String nombre;
    private int cedula;
    private int id;
    private int telefono;

    public Persona (String nombre, int cedula, int id, int telefono){
        this.nombre = nombre;
                this.cedula = cedula;
                        this.id = id;
                                this.telefono = telefono;
                                        
    } 
    public void mostrardatos(){
    System.out.println("Nombre: " + nombre);
    System.out.println("Cédula: " + cedula);
    System.out.println("ID: " + id);
    System.out.println("Teléfono: " + telefono);
    }
    
}
