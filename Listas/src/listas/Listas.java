/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listas;

import java.util.Scanner;

/**
 *
 * @author sala306
 */
public class Listas {

    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        int opc;
        do {
            System.out.println("Menú de listas");
            System.out.println("1. Listas simplemente ligadas.");
            /*System.out.println("2. Listas simplemente ligadas circular.");
            System.out.println("3. Listas doblemente  ligadas.");
            System.out.println("4. Listas doblemente ligadas circular.");*/
            System.out.println("5. Salir.");
            System.out.println("Escriba la opción:");

            opc= sc.nextInt();

            switch(opc)
            {
                case 1:
                    System.out.println("Listas simplemente ligadas");
                    ListaSimplementeLigada Lista1 = new ListaSimplementeLigada();
                    Lista1.InsertarInicio(5);
                    Lista1.MostrarDato();
                    break;

               /* case 2:
                    System.out.println("Opcion 2");
                    break;
                    
                case 3:
                    System.out.println("Opcion 3");
                    break;
                case 4:
                    System.out.println("Opcion 4");
                    break;*/
                case 5:
                    System.out.println("Saliendo");
                    break;   
                default:
                   System.out.println("Opcion por defecto");
                   break;

            }
        }
        while(opc != 5);
        
                
        
    }
    
}
