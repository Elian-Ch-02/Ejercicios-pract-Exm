/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Torre.de.Hanoi.Digital;

/**
 *
 * @author Elian
 */
public class PilaTorre {
    private NodoDisco cabeza; // Referencia al disco en el tope de la torre

    // Constructor para inicializar la torre vacía.
    public PilaTorre() {
        this.cabeza = null;
    }

    // Método para agregar un disco a la torre (push).
    // Verifica si el movimiento es válido: la torre está vacía o el nuevo disco es más pequeño que el tope actual.
    // Bloque crítico: Validación de la regla del juego para evitar colocar un disco grande sobre uno pequeño.
    public boolean agregarDisco(int tamanio) {
        if (!estaVacia() && tamanio >= verTope()) { // Verificar si el disco nuevo es más grande o igual al tope
            System.out.println("Movimiento inválido: No se puede colocar un disco de tamaño " + tamanio + 
                               " sobre uno de tamaño " + verTope());
            return false; // No agregar si es inválido
        }
        NodoDisco nuevo = new NodoDisco(tamanio); // Crear nuevo nodo para el disco
        nuevo.siguiente = cabeza; // El nuevo disco se coloca sobre el actual tope
        cabeza = nuevo; // Actualizar la cabeza al nuevo tope
        return true; // Agregado exitosamente
    }

    // Método para remover el disco del tope (pop).
    // Retorna el tamaño del disco removido.
    // Bloque crítico: Manejo de la remoción solo si la torre no está vacía, simulando el movimiento de discos.
    public int removerDisco() {
        if (estaVacia()) { // Verificar si la torre está vacía
            System.out.println("Torre vacía, no se puede remover disco.");
            return -1; // Valor inválido para indicar error
        }
        int tamanio = cabeza.tamanio; // Obtener el tamaño del disco en el tope
        cabeza = cabeza.siguiente; // Mover la cabeza al siguiente disco
        return tamanio; // Retornar el tamaño del disco removido
    }

    // Método para ver el tamaño del disco en el tope sin removerlo.
    // Bloque crítico: Acceso al tope para validaciones en movimientos, sin modificar la estructura.
    public int verTope() {
        if (estaVacia()) { // Si vacía, retornar un valor que indique "infinito" para comparaciones
            return Integer.MAX_VALUE; // Permite agregar cualquier disco a torre vacía
        }
        return cabeza.tamanio; // Retornar tamaño del tope
    }

    // Método para verificar si la torre está vacía.
    public boolean estaVacia() {
        return cabeza == null;
    }

    // Método para mostrar el contenido de la torre.
    // Imprime los discos desde el tope hasta la base.
    // Bloque crítico: Recorrido de la lista enlazada para visualización del estado de la torre.
    public void mostrarTorre(String nombre) {
        System.out.print("Torre " + nombre + ": ");
        if (estaVacia()) {
            System.out.println("Vacía");
            return;
        }
        NodoDisco temp = cabeza; // Iniciar desde el tope
        while (temp != null) { // Recorrer hacia abajo
            System.out.print(temp.tamanio + " ");
            temp = temp.siguiente;
        }
        System.out.println(); // Nueva línea al final
    }
}
