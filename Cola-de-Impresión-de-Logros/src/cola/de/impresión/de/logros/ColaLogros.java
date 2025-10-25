/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cola.de.impresión.de.logros;

/**
 *
 * @author Elian
 */
public class ColaLogros {
   private NodoLogro cabeza; // Referencia al primer logro en la cola (frente)
    private NodoLogro cola;   // Referencia al último logro en la cola

    // Constructor para inicializar la cola vacía.
    public ColaLogros() {
        this.cabeza = null;
        this.cola = null;
    }

    // Método para agregar un logro al final de la cola (enqueue).
    // Crea un nuevo nodo y lo enlaza al final; actualiza la cola si es necesario.
    // Bloque importante: Maneja el caso de cola vacía (nuevo nodo es tanto cabeza como cola) y el caso general (enlazar al final).
    public void agregarLogro(String nombre, String descripcion, int puntos, String rareza) {
        NodoLogro nuevo = new NodoLogro(nombre, descripcion, puntos, rareza); // Crear nuevo nodo
        if (cabeza == null) { // Si la cola está vacía
            cabeza = nuevo; // El nuevo es la cabeza
            cola = nuevo;   // Y también la cola
        } else {
            cola.siguiente = nuevo; // Enlazar el nuevo al final actual
            cola = nuevo;           // Actualizar la cola al nuevo final
        }
    }

    // Método para mostrar y remover el siguiente logro en la cola (dequeue).
    // Muestra la información del logro en la cabeza y lo remueve.
    // Bloque importante: Verifica si la cola está vacía; actualiza la cabeza después de remoción y resetea cola si queda vacía.
    public void mostrarSiguienteLogro() {
        if (cabeza == null) { // Cola vacía
            System.out.println("No hay logros pendientes.");
            return;
        }
        NodoLogro logro = cabeza; // Obtener el logro del frente
        System.out.println("Logro desbloqueado: Nombre: " + logro.nombre + ", Descripción: " + logro.descripcion +
                           ", Puntos: " + logro.puntos + ", Rareza: " + logro.rareza);
        cabeza = cabeza.siguiente; // Mover la cabeza al siguiente
        if (cabeza == null) { // Si la cola queda vacía
            cola = null;
        }
    }

    // Método para contar el número de logros pendientes en la cola.
    // Recorre la lista desde la cabeza hasta el final contando nodos.
    // Bloque importante: Recorrido lineal de la lista enlazada para obtener el tamaño.
    public int contarLogrosPendientes() {
        int count = 0; // Inicializar contador
        NodoLogro temp = cabeza; // Iniciar desde la cabeza
        while (temp != null) { // Recorrer hasta el final
            count++; // Incrementar por cada nodo
            temp = temp.siguiente; // Avanzar
        }
        return count; // Retornar el total
    }

    // Método para filtrar y contar logros por rareza.
    // Recorre la cola y cuenta cuántos coinciden con la rareza dada.
    // Bloque importante: Recorrido de la lista comparando la rareza (ignorando mayúsculas/minúsculas) y contando coincidencias.
    public int filtrarPorRareza(String rareza) {
        int count = 0; // Inicializar contador
        NodoLogro temp = cabeza; // Iniciar desde la cabeza
        while (temp != null) { // Recorrer la cola
            if (temp.rareza.equalsIgnoreCase(rareza)) { // Comparar rareza ignorando case
                count++; // Incrementar si coincide
            }
            temp = temp.siguiente; // Avanzar
        }
        return count; // Retornar el conteo
    }

    // Método para calcular la suma total de puntos de todos los logros en la cola.
    // Recorre la lista sumando los puntos de cada nodo.
    // Bloque importante: Recorrido de la lista acumulando los puntos; maneja cola vacía implícitamente (suma 0).
    public int calcularPuntosTotales() {
        int suma = 0; // Inicializar suma
        NodoLogro temp = cabeza; // Iniciar desde la cabeza
        while (temp != null) { // Recorrer la cola
            suma += temp.puntos; // Sumar puntos del logro actual
            temp = temp.siguiente; // Avanzar
        }
        return suma; // Retornar la suma total
    }

    // Método para mostrar toda la cola de logros.
    // Recorre la lista e imprime cada logro en orden.
    // Bloque importante: Recorrido de la lista para visualización del estado de la cola.
    public void mostrarColaCompleta() {
        if (cabeza == null) { // Cola vacía
            System.out.println("La cola de logros está vacía.");
            return;
        }
        NodoLogro temp = cabeza; // Iniciar desde la cabeza
        System.out.println("Cola de logros pendientes (de primero a último):");
        while (temp != null) { // Recorrer
            System.out.println("Nombre: " + temp.nombre + ", Descripción: " + temp.descripcion +
                               ", Puntos: " + temp.puntos + ", Rareza: " + temp.rareza);
            temp = temp.siguiente; // Avanzar
        }
    }
}
