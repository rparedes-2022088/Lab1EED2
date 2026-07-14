/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.rubenparedes.lab1eed2;
import java.util.Scanner;

/**
 *
 * @author ruben
 */
public class Lab1EED2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean seguir = true;
        ABB arbol = new ABB();
        int dato = 0;
        int opcion = 0;
        while(seguir){
            System.out.println("Bienvenido al sistema de gestion de arboles binarios.");
            System.out.println("Seleccione una opcion a continuacion:");
            System.out.println("1. Insertar nuevo ID.");
            System.out.println("2. Busqueda de ID.");
            System.out.println("3. Mostrar recorridos.");
            System.out.println("4. Salir.");
            try{
                opcion = sc.nextInt();
                switch(opcion){
                    case 1:
                        System.out.print("Ingrese el dato a insertar en el arbol binario: ");
                        dato = sc.nextInt();
                        arbol.Insertar(dato);
                        break;
                    case 2:
                        System.out.print("Ingrese el dato a buscar en el arbol binario: ");
                        dato = sc.nextInt();
                        if(arbol.Busqueda(dato) == true){
                            System.out.println("El dato si se encuentra dentro del arbol binario");
                        } else {
                            System.out.println("El dato no se encuentra dentro del arbol binario");
                        }
                        break;
                    case 3:
                        System.out.println("Recorrido en pre-orden:");
                        arbol.RecorridoPreOrden();
                        System.out.println("Recorrido en inorden:");
                        arbol.RecorridoInOrden();
                        System.out.println("Recorrido en post-orden:");
                        arbol.RecorridoPostOrden();
                        break;
                    case 4:
                        System.out.println("Saliendo del programa");
                        seguir = false;
                        break;
                    default:
                        System.out.println("Opcion no valida");
                }
            } catch(Exception e){
                System.out.println("La opcion insertada no es un numero entero valido, intente de nuevo");
            }
        }
    }
}
