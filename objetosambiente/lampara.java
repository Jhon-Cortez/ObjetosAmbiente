/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class lampara {
    private double tamaño;
    private String tipoLuz;
    
    public lampara(double tamaño, String tipoLuz){
        this.tamaño = tamaño;
        this.tipoLuz = tipoLuz;
    }
    
    public void iluminar(){
        System.out.println("Te alumbro amigo");
    }
}
