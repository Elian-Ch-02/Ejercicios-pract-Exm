/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package historial.de.partidas;

/**
 *
 * @author Elian
 */
public class NodoPartida {
    String mapa;          // Nombre del mapa donde se jugó la partida
    String resultado;     // Resultado de la partida: "victoria" o "derrota"
    int puntos;           // Puntos ganados en la partida
    int duracion;         // Duración de la partida en minutos
    NodoPartida siguiente; // Referencia al siguiente nodo (partida más antigua)

    // Constructor para inicializar un nuevo nodo con los datos de la partida.
    public NodoPartida(String mapa, String resultado, int puntos, int duracion) {
        this.mapa = mapa;
        this.resultado = resultado;
        this.puntos = puntos;
        this.duracion = duracion;
        this.siguiente = null; // Inicialmente, no hay partida anterior
    }
}
