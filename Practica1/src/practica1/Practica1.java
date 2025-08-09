/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1;

/**
 *
 * @author diani
 */
public class Practica1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Alumno alumno=new Alumno(); //instanciar
       Alumno y = new Alumno();
       //imprimir valores iniciales al crearse objeto y
       System.out.println(y.getMatricula ());
       System.out.println(y.getNombre());
       System.out.println(y.getApellidoPaterno());
       System.out.println(y.getCarrera());
       System.out.println(y.getEdad());
       
       Alumno z= new Alumno("Alberto" , "123123");
       //imprimir valores del objeto z
       System.out.println(z.getMatricula ());
       System.out.println(z.getNombre());
       System.out.println(z.getApellidoPaterno());
       System.out.println(z.getCarrera());
       System.out.println(z.getEdad());
       
       
        
       
       y.setMatricula("ASDHE");
       y.setNombre("Guillermo");
       y.setApellidoPaterno("Pucheta");
       y.setCarrera("Sistemas computacionales");
       y.setEdad(39);
    }
    
}
