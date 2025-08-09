/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author diani
 */
public class Practica01 {
    //atributos
    private String nombre;
    private String sexo;
    private String ciudad;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    
    //constructores
    public Practica01 (){
        
    }
    public Practica01 (String nombre, String sexo, String ciudad){
       this.nombre = nombre;
       this.sexo= sexo;
       this.ciudad= ciudad;
    }
            
    

    
}
