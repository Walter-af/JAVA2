/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package holamundo;

/**
 *
 * @author mariopalma
 */
public class Estudiante {
    String nombre;
    String apellido;
    int cedula;
    
    public void imprimir(){
        System.out.println("El nombre: "+nombre+" su apellido:"+ apellido+" su cedula:"+cedula);
    }        
    public void imprimirCedula(){
        System.out.println("la cedula del estudiante es:"+cedula);
    } 
               
}
