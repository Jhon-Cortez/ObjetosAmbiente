/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class mouse {
    private String marca;
    private String color;
    private String modelo;
    private String tipoSensor;
    
    public mouse(String marca, String color, String modelo, String tipoSensor){
        this.marca = marca;
        this.color = color;
        this.modelo = modelo;
        this.tipoSensor = tipoSensor;
    }
    
    public void moverCursor(){
        System.out.println("Muevo el cursor");
    }
}
