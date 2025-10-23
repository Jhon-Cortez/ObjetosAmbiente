/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class televisor {
    private double tamaño;
    private String color;
    private String marca;
    private double voltaje;
    
    public televisor(double tamaño, String color, String marca, double voltaje){
        this.tamaño = tamaño;
        this.color = color;
        this.marca = marca;
        this.voltaje = voltaje;
    }
    public void mostrarImagen(){
        System.out.println("Imagen");
    }
    public void emitirSonido(){
        System.out.println("Sonido");
    }
}
