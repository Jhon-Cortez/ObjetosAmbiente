/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class casillero {
    private String color;
    private double capacidad;
    private String marca;
    private String material;
    
    public casillero(String color, double capacidad, String marca, String material){
        this.color = color;
        this.capacidad = capacidad;
        this.marca = marca;
        this.material = material;
    }
    
    public void guardarCosas(){
        System.out.println("Te guardo las cosas bro!");
    }
}
