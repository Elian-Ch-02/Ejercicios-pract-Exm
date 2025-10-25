/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cola.de.impresión.de.logros;

/**
 *
 * @author Elian
 */
public class NodoLogro {
     String nombre;        // Nombre del logro
    String descripcion;   // Descripción del logro
    int puntos;           // Puntos otorgados por el logro
    String rareza;        // Rareza del logro (común, raro, épico, legendario)
    NodoLogro siguiente;  // Referencia al siguiente nodo en la cola

    // Constructor para inicializar un nuevo nodo con los datos del logro.
    public NodoLogro(String nombre, String descripcion, int puntos, String rareza) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.puntos = puntos;
        this.rareza = rareza;
        this.siguiente = null; // Inicialmente, no hay siguiente logro
    }
}
