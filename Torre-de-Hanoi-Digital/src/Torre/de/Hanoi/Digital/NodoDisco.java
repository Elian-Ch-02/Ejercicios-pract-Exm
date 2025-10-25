/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Torre.de.Hanoi.Digital;

/**
 *
 * @author Elian
 */
public class NodoDisco {
    int tamanio;          // Tamaño del disco (1 es el más pequeño, valores mayores son discos más grandes)
    NodoDisco siguiente;  // Referencia al siguiente nodo (disco debajo en la torre)

    // Constructor para inicializar un nuevo nodo con el tamaño del disco.
    public NodoDisco(int tamanio) {
        this.tamanio = tamanio;
        this.siguiente = null; // Inicialmente, no hay disco debajo
    }
}
