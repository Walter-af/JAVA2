/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package holamundo;

/**
 *
 * @author mariopalma
 */
public class HolaMundo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //mi primer proyecto
        
       Estudiante a1= new Estudiante();
       a1.nombre="Mario";
       a1.apellido="Palma";
       a1.cedula=11111;
       
       a1.imprimir();
       
        
        Estudiante a2= new Estudiante();
       a2.nombre="Mario";
       a2.apellido="Palma";
       a2.cedula=11111;
       
       a2.imprimir();
       
       Estudiante a3= new Estudiante();
       a3.nombre="Mario";
       a3.apellido="Palma";
       a3.cedula=11111;
       
       a3.imprimir();
       
       
       Maestro m1=new Maestro();
       m1.nombre="Alicia";
       m1.telefono="09999999";
       
       m1.imprimirNombre();
       m1.imprimir();
               
       
    }
    
}
