/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacionorientadaobjetos;

/**
 *
 * @author sala311
 */
public class Persona {
    private String nombre;
    int edad;
    
    public Persona(String nombre, int edad)
    {
        this.nombre=nombre;
        this.edad=edad;
    }
    public Persona(String nombre)
    {
        this.nombre=nombre;
        
    }
    
    public void AsiganrNombre(String nombre)
    {
      this.nombre=nombre;  
    }
    
    public void Saludar()
    {
        System.out.println("Hola, mi nombre es " + nombre);
    }
}
