/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class puerta {
   private double alto;
   private double ancho;
   private String material;
   
   public puerta(double alto, double ancho,String material){
       this.alto = alto;
       this.ancho = ancho;
       this.material = material;
   }
   
   public void abrir(){
       System.out.println("Me abro");
   }
   public void cerrar(){
       System.out.println("Me cierro");
   }
}

