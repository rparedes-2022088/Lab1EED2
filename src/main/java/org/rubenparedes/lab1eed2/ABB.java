/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.rubenparedes.lab1eed2;

/**
 *
 * @author ruben
 */
public class ABB {
    private Nodo raiz;
    //Busqueda
    private boolean BusquedaRecursiva(Nodo nodoActual, int valor){
        if(nodoActual == null){
            return false;
        } else if(nodoActual.dato == valor){
            return true;
        } else if(valor < nodoActual.dato){
            return BusquedaRecursiva(nodoActual.izquierdo, valor);
        } else {
            return BusquedaRecursiva(nodoActual.derecho, valor);
        }
    }
    
    public boolean Busqueda(int valor){
        return BusquedaRecursiva(raiz, valor);
    }
    
    //Insertar
    public void Insertar(int valor){
        raiz = InsertarRecursivo(raiz, valor);
    } 
    
    private Nodo InsertarRecursivo(Nodo nodoActual, int valor){
        if(nodoActual == null){
            return new Nodo(valor);
        } else if(valor < nodoActual.dato){
            nodoActual.izquierdo = InsertarRecursivo(nodoActual.izquierdo, valor);
        } else if(valor > nodoActual.dato){
            nodoActual.derecho = InsertarRecursivo(nodoActual.derecho, valor);
        } else {
            System.out.println("El dato que ingreso ya estaba insertado, intente con un numero diferente");
        }
        return nodoActual;
    }
    
    //Recorrer
    public void RecorridoInOrden() {
        InOrden(raiz); 
        System.out.println();
    }
    
    private void InOrden(Nodo actual) {
        if (actual != null) {
            InOrden(actual.izquierdo);
            System.out.print(actual.dato + " ");
            InOrden(actual.derecho);
        }
    }

    public void RecorridoPreOrden() {
        PreOrden(raiz);
        System.out.println();
    }

    private void PreOrden(Nodo actual) {
        if (actual != null) {
            System.out.print(actual.dato + " ");
            PreOrden(actual.izquierdo);
            PreOrden(actual.derecho);
        }
    }

    public void RecorridoPostOrden() {
        PostOrden(raiz);
        System.out.println();
    }

    private void PostOrden(Nodo actual) {
        if (actual != null) {
            PostOrden(actual.izquierdo);
            PostOrden(actual.derecho);
            System.out.print(actual.dato + " ");
        }
    }
}
