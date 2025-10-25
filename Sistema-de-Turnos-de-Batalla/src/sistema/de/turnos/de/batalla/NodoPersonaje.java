/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.de.turnos.de.batalla;

/**
 *
 * @author Elian
 */
public class NodoPersonaje {
    String nombre;          // Nombre del personaje
    int velocidad;          // Velocidad que determina el orden de turno
    int hp;                 // Puntos de vida (HP)
    int ataque;             // Valor de ataque
    NodoPersonaje siguiente; // Referencia al siguiente nodo

    // Constructor para inicializar un nuevo nodo con los datos del personaje.
    public NodoPersonaje(String nombre, int velocidad, int hp, int ataque) {
        this.nombre = nombre;
        this.velocidad = velocidad;
        this.hp = hp;
        this.ataque = ataque;
        this.siguiente = null;
    }
}
