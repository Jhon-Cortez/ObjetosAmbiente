/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class aireAcondicionado {
    private int tamaño;
    private String color;
    private String marca;
    
    
    
    public aireAcondicionado(int tamaño, String color, String marca, int par1){
        this.tamaño = tamaño;
        this.color = color;
        this.marca = marca;
    
    }
    public void enfriar(){
        System.out.println("Efriar el aire");
    }
    public void votarAire(){
        System.out.println("Votar el aire que ya enfrio");
    }
}
