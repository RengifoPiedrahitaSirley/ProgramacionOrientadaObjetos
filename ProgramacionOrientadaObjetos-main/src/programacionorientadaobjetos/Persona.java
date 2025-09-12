
package programacionorientadaobjetos;

public class Persona {
    private String nombre;
    protected int edad;
    
    //Constructor, inicializa nombre, edad
    public Persona(String nombre, int edad)
    {
        this.nombre = nombre;
        this.edad = edad;
    }

    //Constructor, inicializa nombre
    public Persona(String nombre) {
        this.nombre = nombre;
    }
    
    //Asignar nombre
    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }
    
    //Devolver nombre
    public String getNombre()
    {
        return nombre;
    }
    
    public int getEdad()
    {
        return edad;
    }
    
    public void setEdad(int edad)
    {
        this.edad = edad;
    }
    
    public void Saludar()
    {
        System.out.println("Hola, mi nombre es: " + nombre);
    }
    
}
