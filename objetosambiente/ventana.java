/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class ventana {
    private String tipo;
    private double tamaño;
    private String material;
    
    public ventana(String tipo, double tamaño, String material){
        this.tipo = tipo;
        this.tamaño = tamaño;
        this.material = material;
    }
    
    public void abrir(){
        System.out.println("Me abro");
    }
    public void cerrar(){
        System.out.println("Me cierro");
    }
}
