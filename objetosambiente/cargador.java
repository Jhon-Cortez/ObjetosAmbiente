/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class cargador {
    private String marca;
    private double capacidad;
    private double largo;
    private String tipoPuerto;
    
    public cargador(String marca, double capacidad, double largo, String tipoPuerto){
        this.marca = marca;
        this.capacidad = capacidad;
        this.largo = largo;
        this.tipoPuerto = tipoPuerto;
    }
    
    public void cargar(){
        System.out.println("Estoy cargando algo");
    }
}
