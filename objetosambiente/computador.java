/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class computador {
    private String marca;
    private String modelo;
    private String color;
    
    public computador(String marca, String modelo, String color){
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
    }
    
    public void encender(){
        System.out.println("Me enciendo");
    }
    public void apagar(){
        System.out.println("Me apago");
    }
    public void mostrarImagen(){
        System.out.println("Muestro imagen");
    }
    public void emitirSonido(){
        System.out.println("Emito sonidos jiji");
    }
}
