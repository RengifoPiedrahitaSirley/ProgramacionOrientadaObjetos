/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programacionorientadaobjetos;

/**
 *
 * @author sala311
 */
public class ProgramacionOrientadaObjetos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Persona persona1= new Persona("Vanessa Rengifo", 21);
        //Persona persona1 = new Persona();
        //persona1.AsiganrNombre("Vanessa Rengifo");
        //persona1.nombre="Vanessa Rengifo";
        //persona1.edad=21;
        
        Persona Persona2 = new Persona("juan");      
        //Persona persona2 = new Persona();
        //persona2.AsiganrNombre("Felipe Medina");
        //persona2.nombre="Felipe Medina";
        Persona2.edad=23;
        
        persona1.Saludar();
        Persona2.Saludar();
    }
    
}
