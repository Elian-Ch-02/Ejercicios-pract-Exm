/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niveles.de.plataformas;

/**
 *
 * @author Elian
 */
public class NodoNivel {
    
    int numero;
    String nombre;
    String dificultad;
    int estrellas;
    NodoNivel siguiente;

    public NodoNivel(int numero, String nombre, String dificultad, int estrellas) {
        this.numero = numero;
        this.nombre = nombre;
        this.dificultad = dificultad;
        this.estrellas = estrellas;
        this.siguiente = null;
    }
    
}
