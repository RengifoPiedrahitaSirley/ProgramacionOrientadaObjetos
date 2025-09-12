/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listas;


public class ListaSimplementeLigada {
    private Nodo punta;

    public ListaSimplementeLigada() {
        punta = null;
    }

    public Nodo getPunta() {
        return punta;
    }

    public void setPunta(Nodo punta) {
        this.punta = punta;
    }
    
    public void MostrarDato(){
        Nodo p= punta;
         if (punta == null){
             System.out.println("La lista esta vacia");
        }else{
            while(p !=null){
                 System.out.println(p.getDato());
                 p = p.getEnlace();
            }
           
        }
    }
    
    public void InsertarInicio(int dato){
        Nodo X = new Nodo(dato);
        
         if (punta != null){
            X.setEnlace(punta);
        }
         
         punta = X;
    }
    
    public void InsertarFinal(int dato){
        Nodo X = new Nodo(dato);
        Nodo p= punta;
        
        if (punta == null){
            punta = X;
        }else{
            while(p.getEnlace()!=null){
                p = p.getEnlace();  
            }
            p.setEnlace(X);
        }
    }

}
