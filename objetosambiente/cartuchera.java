/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class cartuchera {
    private double capacidad;
    private String color;
    private int numCierres;
    
    public cartuchera(double capacidad, String color, int numCierres){
        this.capacidad = capacidad;
        this.color = color;
        this.numCierres = numCierres;
    }
    public void guardarCosas(){
        System.out.println("Guardo tus cosas amigo");
    }
}
