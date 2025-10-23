/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package objetosambiente;

/**
 *
 * @author LENOVO
 */
public class ObjetosAmbiente {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       silla silla1 = new silla("verde",3,"Aluminio");
       silla silla2 = new silla("azul",2,"Aluminio");
       silla silla3 = new silla("verde",3,"Aluminio");
       silla silla4 = new silla("cafe",5,"Aluminio");
       silla silla5 = new silla("verde",3,"Aluminio");
       
       
       televisor televisor1 = new televisor(60,"negro","Samsung",120);
       televisor televisor2 = new televisor(55,"negro","LG",120);
       televisor televisor3 = new televisor(120,"azul","Samsung",120);
       televisor televisor4 = new televisor(40,"negro","Olimpo",120);
       televisor televisor5 = new televisor(32,"negro","Samsung",120);
       
       aireAcondicionado aireAcondicionado1 = new aireAcondicionado(3,"blanco","lg",120);
       aireAcondicionado aireAcondicionado2 = new aireAcondicionado(3,"blanco","lg",120);
       aireAcondicionado aireAcondicionado3 = new aireAcondicionado(3,"blanco","lg",120);
       aireAcondicionado aireAcondicionado4 = new aireAcondicionado(3,"blanco","lg",120);
       aireAcondicionado aireAcondicionado5 = new aireAcondicionado(3,"blanco","lg",120);
       
       
       mesa mesa1 = new mesa(12,4,"rojo");
       mesa mesa2 = new mesa(12,4,"rojo");
       mesa mesa3 = new mesa(12,4,"amarillo");
       mesa mesa4 = new mesa(12,4,"rojo");
       mesa mesa5 = new mesa(12,4,"verde");
       
       
       tablero tablero1 = new tablero(12,"blanco");
       tablero tablero2 = new tablero(12,"blanco");
       tablero tablero3 = new tablero(12,"blanco");
       tablero tablero4 = new tablero(12,"blanco");
       tablero tablero5 = new tablero(12,"blanco");
      
       
       pared pared1 = new pared(12,45,"blanco","concreto");
       pared pared2 = new pared(12,45,"blanco","concreto");
       pared pared3 = new pared(12,45,"blanco","concreto");
       pared pared4 = new pared(12,45,"blanco","concreto");
       pared pared5 = new pared(12,45,"blanco","concreto");
       
       marcador marcador1 = new marcador("a","azul","negro");
       marcador marcador2 = new marcador("a","azul","negro");
       marcador marcador3 = new marcador("a","azul","negro");
       marcador marcador4 = new marcador("a","azul","negro");
       marcador marcador5 = new marcador("a","azul","negro");

       persona persona1 = new persona("jhon", "colombiano", 1.55, "liso");
       persona persona2 = new persona("jhon", "colombiano", 1.55, "liso");
       persona persona3 = new persona("jhon", "colombiano", 1.55, "liso");        
       persona persona5 = new persona("jhon", "colombiano", 1.55, "liso");
        

       casillero casillero1 = new casillero("madera",3,"blanco","acero");
       casillero casillero2 = new casillero("madera",3,"blanco","acero");
       casillero casillero3 = new casillero("madera",3,"blanco","acero");
       casillero casillero4 = new casillero("madera",3,"blanco","acero");
       casillero casillero5 = new casillero("madera",3,"blanco","acero");


       lampara lampara1 = new lampara(1,"led");
       lampara lampara2 = new lampara(1,"led");
       lampara lampara3 = new lampara(2,"led");
       lampara lampara4 = new lampara(1,"led");
       lampara lampara5 = new lampara(2,"led");

       puerta puerta1 = new puerta(2,1,"madera");
       puerta puerta2 = new puerta(2,1,"madera");
       puerta puerta3 = new puerta(2,1,"vidrio");
       puerta puerta4 = new puerta(2,1,"madera");
       puerta puerta5 = new puerta(2,1,"madera");

       computador computador1 = new computador("lenovo","idepad","gris");
       computador computador2 = new computador("lenovo","idepad","gris");
       computador computador3 = new computador("lenovo","idepad","negro");
       computador computador4 = new computador("lenovo","idepad","gris");
       computador computador5 = new computador("lenovo","idepad","gris");


       cargador cargador1 = new cargador("lenovo",120,5,"tipo c");
       cargador cargador2 = new cargador("lenovo",120,5,"tipo c");
       cargador cargador3 = new cargador("lenovo",120,5,"tipo a");
       cargador cargador4 = new cargador("lenovo",120,5,"tipo c");
       cargador cargador5 = new cargador("lenovo",120,5,"tipo c");
    }
    
}
