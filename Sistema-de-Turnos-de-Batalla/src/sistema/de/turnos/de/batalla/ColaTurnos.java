/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.de.turnos.de.batalla;

/**
 *
 * @author Elian
 */
public class ColaTurnos {
    NodoPersonaje frente; // Referencia al frente de la cola (próximo en actuar)
    private NodoPersonaje fin;    // Referencia al final de la cola para inserciones eficientes al final

    // Constructor para inicializar la cola vacía.
    public ColaTurnos() {
        this.frente = null;
        this.fin = null;
    }

    // Método para insertar un personaje ordenado por velocidad descendente.
    // Bloque importante: Inserción ordenada en la lista enlazada para mantener el orden de turnos basado en velocidad (mayor velocidad al frente).
    // Recorre la lista para encontrar la posición correcta y actualiza frente o fin si es necesario.
    public void insertarPorVelocidad(String nombre, int velocidad, int hp, int ataque) {
        NodoPersonaje nuevo = new NodoPersonaje(nombre, velocidad, hp, ataque);
        if (frente == null) { // Cola vacía
            frente = fin = nuevo;
        } else if (nuevo.velocidad > frente.velocidad) { // Insertar al inicio si es el más rápido
            nuevo.siguiente = frente;
            frente = nuevo;
        } else { // Insertar en posición intermedia o al final
            NodoPersonaje temp = frente;
            while (temp.siguiente != null && nuevo.velocidad <= temp.siguiente.velocidad) {
                temp = temp.siguiente;
            }
            nuevo.siguiente = temp.siguiente;
            temp.siguiente = nuevo;
            if (nuevo.siguiente == null) {
                fin = nuevo;
            }
        }
    }

    // Método para obtener el siguiente turno: remueve y retorna el personaje del frente.
    // Bloque importante: Desencola el personaje con el turno actual (el más rápido o siguiente en orden), actualizando frente y fin si es necesario.
    public NodoPersonaje siguienteTurno() {
        if (frente == null) {
            return null;
        }
        NodoPersonaje temp = frente;
        frente = frente.siguiente;
        if (frente == null) {
            fin = null;
        }
        temp.siguiente = null; // Desconectar del resto
        return temp;
    }

    // Método para reinsertar un personaje al final de la cola.
    // Bloque importante: Permite mantener la rotación de turnos al agregar de nuevo al personaje después de su acción, preservando el orden relativo para la siguiente ronda.
    public void reinsertarAlFinal(NodoPersonaje personaje) {
        personaje.siguiente = null;
        if (frente == null) {
            frente = fin = personaje;
        } else {
            fin.siguiente = personaje;
            fin = personaje;
        }
    }

    // Método para eliminar un personaje por nombre (usado cuando es derrotado).
    // Bloque importante: Recorre la lista para encontrar y remover el nodo con el nombre dado, actualizando enlaces y frente/fin si es necesario.
    public void eliminarDerrotado(String nombre) {
        if (frente == null) {
            return;
        }
        if (frente.nombre.equals(nombre)) {
            frente = frente.siguiente;
            if (frente == null) {
                fin = null;
            }
            return;
        }
        NodoPersonaje temp = frente;
        while (temp.siguiente != null) {
            if (temp.siguiente.nombre.equals(nombre)) {
                temp.siguiente = temp.siguiente.siguiente;
                if (temp.siguiente == null) {
                    fin = temp;
                }
                return;
            }
            temp = temp.siguiente;
        }
    }

    // Método para mostrar el orden actual de turnos.
    // Bloque importante: Recorre la lista enlazada desde el frente para imprimir la información de cada personaje en el orden de actuación.
    public void mostrarOrdenTurnos() {
        if (frente == null) {
            System.out.println("La cola de turnos está vacía.");
            return;
        }
        NodoPersonaje temp = frente;
        System.out.println("Orden de turnos:");
        while (temp != null) {
            System.out.println(temp.nombre + " (Vel: " + temp.velocidad + ", HP: " + temp.hp + ", Atk: " + temp.ataque + ")");
            temp = temp.siguiente;
        }
    }

    // Método auxiliar para obtener el tamaño actual de la cola.
    // Bloque importante: Recorre la lista para contar los nodos, usado en la simulación para procesar una ronda completa.
    public int getSize() {
        int count = 0;
        NodoPersonaje temp = frente;
        while (temp != null) {
            count++;
            temp = temp.siguiente;
        }
        return count;
    }
}
