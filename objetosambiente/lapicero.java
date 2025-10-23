/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class lapicero {
    private String colorTint;
    private double tamaño;
    
    public lapicero(String colorTint, double tamaño){
        this.colorTint = colorTint;
        this.tamaño = tamaño;
    }
    public void escribir(){
        System.out.println("Escribo en una hoja :D");
    }
}
