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
        a2.setNombre("");
        a2.setApellido("Ostaisa");
        a2.setCedula(88888888);
       
       a2.imprimir();
       
       Estudiante a3= new Estudiante("Juan","Sanches");
       a3.nombre="Juan Luis";
       a3.cedula=99999;
       a3.imprimir();
       
       Estudiante a4=new Estudiante("Pamela","Almeida",1234567);
       a4.imprimir();
       
      /* Maestro m1=new Maestro();
       m1.nombre="Alicia";
       m1.telefono="09999999";
       
       m1.imprimirNombre();
       m1.imprimir();
        */       
       
    }
    
}
