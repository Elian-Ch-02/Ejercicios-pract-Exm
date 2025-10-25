/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.matchmaking;

/**
 *
 * @author Elian
 */
public class NodoJugador {
    String nombre;        // Nombre del jugador
    int rango;            // Rango del jugador (1-100)
    String region;        // Región del jugador (NA, EU, ASIA)
    NodoJugador siguiente; // Referencia al siguiente nodo en la cola

    // Constructor para inicializar un nuevo nodo con los datos del jugador.
    public NodoJugador(String nombre, int rango, String region) {
        this.nombre = nombre;
        this.rango = rango;
        this.region = region;
        this.siguiente = null; // Inicialmente, no hay siguiente jugador
    }
}
