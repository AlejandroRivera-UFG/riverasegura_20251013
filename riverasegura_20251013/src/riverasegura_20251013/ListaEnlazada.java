/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riverasegura_20251013;

/**
 *
 * @author Ale
 */
public class ListaEnlazada {
    private Nodo cabeza;
    
    public void insertarFinal(int data){
        Nodo nuevoNodo = new Nodo(data);
        
        if (cabeza == null) {
            cabeza = nuevoNodo;
        }else{
            Nodo actual = cabeza;
            while(actual.siguiente != null){
                actual = actual.siguiente;
            }
            actual.siguiente = nuevoNodo;
        }
    }
    
    public void insertarInicio(int data){
        Nodo nuevoNodo = new Nodo(data);
        
        nuevoNodo.siguiente = cabeza;
        cabeza = nuevoNodo;
    }
    
    public void agregarEn(int posicion, int data){
        
        Nodo nuevoNodo = new Nodo(data);
        if(posicion == 0){
            nuevoNodo.siguiente = cabeza;
            cabeza = nuevoNodo;
            return;
        }
        Nodo actual = cabeza;
        for (int i = 0; i < posicion -1 && actual != null; i++) {
            actual = actual.siguiente;
        }
        if(actual == null){
            System.out.println("Posicion fuera del rango");

        }
        
        nuevoNodo.siguiente = actual.siguiente;
        actual.siguiente = nuevoNodo;
    }
    
    public void eliminar(int data){
        
        if(cabeza == null){
            System.out.println("La lista esta vacia, no puede eliminar datos");
        }
        if(cabeza.data == data){
            cabeza = cabeza.siguiente;
        }
        
        Nodo actual = cabeza;
        while(actual.siguiente != null && actual.siguiente.data != data){
            actual = actual.siguiente;
        }
        if(actual.siguiente != null){
            actual.siguiente = actual.siguiente.siguiente;
        }
    }
    
    public void mostrar(){
        Nodo actual = cabeza;
        while(actual != null){
            System.out.print(actual.data + " -> ");
            actual = actual.siguiente;
        }
        System.out.print("null ");
    }
}
