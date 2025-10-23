/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class persona {
    private String nombre;
    private String raza;
    private double estatura;
    private String tipoPelo;
    
    public persona(String nombre, String raza, double estatura, String tipoPelo){
        this.nombre = nombre;
        this.raza = raza;
        this.estatura = estatura;
        this.tipoPelo = tipoPelo;
    }
    
    public void caminar(){
        System.out.println("Caminar!!!!!!!!!!");
    }
    public void ver(){
        System.out.println("Esta mirando algo jijiajsdas");
    }
    public void ole(){
        System.out.println("esta oliendo algo");
    }
    public void sentarce(){
        System.out.println("Sentarce");
    }
    public void salttar(){
        System.out.println("Saltaa");
    }
    public void moverse(){
        System.out.println("Se mueve");
    }
}
