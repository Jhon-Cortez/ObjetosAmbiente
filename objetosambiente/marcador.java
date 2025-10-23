/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class marcador {
    private String marca;
    private String color;
    private String colorTinta;
    
    public marcador (String marca, String color, String colorTinta){
        this.marca = marca;
        this.color = color;
        this.colorTinta = colorTinta;
     }
    public void escribir(){
        System.out.println("Escribir jiji");
    }
}
