/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventario.de.objetos.rpg;

/**
 *
 * @author Elian
 */
public class NodoItem {
    String nombre;      // Nombre del item
    String tipo;        // Tipo del item (espada, poción, armadura)
    int valorOro;       // Valor en monedas de oro
    NodoItem siguiente; // Referencia al siguiente nodo en la lista

    // Constructor para inicializar un nuevo nodo con los datos del item.
    public NodoItem(String nombre, String tipo, int valorOro) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.valorOro = valorOro;
        this.siguiente = null; // Inicialmente, no hay siguiente nodo
    }
}
