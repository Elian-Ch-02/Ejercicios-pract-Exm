/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.matchmaking;

/**
 *
 * @author Elian
 */
public class ColaMatchmaking {
    private NodoJugador cabeza; // Referencia al primer jugador en la cola (frente)
    private NodoJugador cola;   // Referencia al último jugador en la cola

    // Constructor para inicializar la cola vacía.
    public ColaMatchmaking() {
        this.cabeza = null;
        this.cola = null;
    }

    // Método para agregar un jugador al final de la cola (enqueue).
    // Crea un nuevo nodo y lo enlaza al final; actualiza la cola si es necesario.
    // Bloque importante: Maneja el caso de cola vacía (nuevo nodo es tanto cabeza como cola) y el caso general (enlazar al final).
    public void agregarJugador(String nombre, int rango, String region) {
        NodoJugador nuevo = new NodoJugador(nombre, rango, region); // Crear nuevo nodo
        if (cabeza == null) { // Si la cola está vacía
            cabeza = nuevo; // El nuevo es la cabeza
            cola = nuevo;   // Y también la cola
        } else {
            cola.siguiente = nuevo; // Enlazar el nuevo al final actual
            cola = nuevo;           // Actualizar la cola al nuevo final
        }
    }

    // Método para emparejar dos jugadores: saca los dos primeros de la cola (dequeue dos veces).
    // Muestra los jugadores emparejados si hay al menos dos; de lo contrario, indica que no es posible.
    // Bloque importante: Verifica si hay al menos dos jugadores antes de dequeue; actualiza la cabeza después de cada remoción y resetea cola si queda vacía.
    public void emparejarDosJugadores() {
        if (cabeza == null || cabeza.siguiente == null) { // Verificar si hay menos de dos jugadores
            System.out.println("No hay suficientes jugadores para emparejar (necesita al menos 2).");
            return;
        }
        // Dequeue primer jugador
        NodoJugador jugador1 = cabeza;
        cabeza = cabeza.siguiente;
        // Dequeue segundo jugador
        NodoJugador jugador2 = cabeza;
        cabeza = cabeza.siguiente;
        // Si la cola queda vacía después de remover, resetear cola
        if (cabeza == null) {
            cola = null;
        }
        // Mostrar el emparejamiento
        System.out.println("Emparejados: " + jugador1.nombre + " (Rango: " + jugador1.rango + ", Región: " + jugador1.region + 
                           ") con " + jugador2.nombre + " (Rango: " + jugador2.rango + ", Región: " + jugador2.region + ")");
    }

    // Método para ver el siguiente jugador en la cola sin removerlo (peek).
    // Muestra la información del jugador en la cabeza.
    // Bloque importante: Verifica si la cola está vacía antes de acceder a la cabeza para evitar errores.
    public void verSiguienteEnCola() {
        if (cabeza == null) { // Cola vacía
            System.out.println("La cola está vacía.");
            return;
        }
        System.out.println("Siguiente en cola: " + cabeza.nombre + " (Rango: " + cabeza.rango + ", Región: " + cabeza.region + ")");
    }

    // Método para contar el número de jugadores en la cola.
    // Recorre la lista desde la cabeza hasta el final contando nodos.
    // Bloque importante: Recorrido lineal de la lista enlazada para obtener el tamaño, ya que no mantenemos un contador separado.
    public int contarJugadoresEnCola() {
        int count = 0; // Inicializar contador
        NodoJugador temp = cabeza; // Iniciar desde la cabeza
        while (temp != null) { // Recorrer hasta el final
            count++; // Incrementar por cada nodo
            temp = temp.siguiente; // Avanzar
        }
        return count; // Retornar el total
    }

    // Método para obtener el tiempo de espera estimado.
    // Asume 30 segundos por jugador en la cola, representando el tiempo de espera para un nuevo jugador (30 seg * tamaño actual).
    // Bloque importante: Calcula basado en el tamaño de la cola, asumiendo un tiempo fijo por jugador ahead.
    public int obtenerTiempoEsperaEstimado() {
        return 30 * contarJugadoresEnCola(); // 30 seg por jugador en cola
    }

    // Método para mostrar toda la cola.
    // Recorre la lista e imprime cada jugador en orden.
    // Bloque importante: Similar al conteo, recorre la lista para visualización del estado de la cola.
    public void mostrarCola() {
        if (cabeza == null) { // Cola vacía
            System.out.println("La cola está vacía.");
            return;
        }
        NodoJugador temp = cabeza; // Iniciar desde la cabeza
        System.out.println("Cola de matchmaking (de frente a final):");
        while (temp != null) { // Recorrer
            System.out.println(temp.nombre + " (Rango: " + temp.rango + ", Región: " + temp.region + ")");
            temp = temp.siguiente; // Avanzar
        }
    }
}
