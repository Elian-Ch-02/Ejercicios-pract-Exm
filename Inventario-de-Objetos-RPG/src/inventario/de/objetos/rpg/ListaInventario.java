/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventario.de.objetos.rpg;

/**
 *
 * @author Elian
 */
public class ListaInventario {
    private NodoItem cabeza; // Referencia al primer nodo de la lista

    // Constructor para inicializar la lista vacía.
    public ListaInventario() {
        this.cabeza = null; // La lista comienza sin elementos
    }

    // Método para agregar un nuevo item al final de la lista.
    // Crea un nuevo nodo y lo enlaza al último nodo existente.
    public void agregarItem(String nombre, String tipo, int valor) {
        NodoItem nuevo = new NodoItem(nombre, tipo, valor); // Crear el nuevo nodo
        if (cabeza == null) { // Si la lista está vacía
            cabeza = nuevo; // El nuevo nodo se convierte en la cabeza
        } else {
            NodoItem temp = cabeza; // Iniciar desde la cabeza
            while (temp.siguiente != null) { // Recorrer hasta el último nodo
                temp = temp.siguiente;
            }
            temp.siguiente = nuevo; // Enlazar el nuevo nodo al final
        }
    }

    // Método para eliminar un item por su nombre.
    // Busca el nodo con el nombre dado y lo remueve de la lista, ajustando los enlaces.
    public void eliminarItem(String nombre) {
        if (cabeza == null) { // Si la lista está vacía, no hacer nada
            System.out.println("Inventario vacío, no se puede eliminar.");
            return;
        }
        if (cabeza.nombre.equalsIgnoreCase(nombre)) { // Si el item a eliminar es la cabeza
            cabeza = cabeza.siguiente; // Mover la cabeza al siguiente nodo
            return;
        }
        NodoItem temp = cabeza; // Iniciar desde la cabeza
        while (temp.siguiente != null) { // Recorrer la lista
            if (temp.siguiente.nombre.equalsIgnoreCase(nombre)) { // Si el siguiente nodo es el que se busca
                temp.siguiente = temp.siguiente.siguiente; // Saltar el nodo a eliminar
                return;
            }
            temp = temp.siguiente;
        }
        System.out.println("Item no encontrado: " + nombre); // Si no se encuentra el item
    }

    // Método para buscar y mostrar todos los items de un tipo específico.
    // Recorre la lista y imprime los items que coincidan con el tipo.
    public void buscarPorTipo(String tipo) {
        NodoItem temp = cabeza; // Iniciar desde la cabeza
        boolean encontrado = false; // Bandera para verificar si se encontraron items
        System.out.println("Items de tipo '" + tipo + "':");
        while (temp != null) { // Recorrer la lista
            if (temp.tipo.equalsIgnoreCase(tipo)) { // Si el tipo coincide
                System.out.println("Nombre: " + temp.nombre + ", Tipo: " + temp.tipo + ", Valor: " + temp.valorOro);
                encontrado = true;
            }
            temp = temp.siguiente;
        }
        if (!encontrado) { // Si no se encontraron items
            System.out.println("No se encontraron items de tipo '" + tipo + "'.");
        }
    }

    // Método para calcular el valor total en oro de todos los items.
    // Suma el valorOro de cada nodo en la lista.
    public int calcularValorTotal() {
        int total = 0; // Inicializar el total en 0
        NodoItem temp = cabeza; // Iniciar desde la cabeza
        while (temp != null) { // Recorrer la lista
            total += temp.valorOro; // Sumar el valor del item actual
            temp = temp.siguiente;
        }
        return total; // Retornar el total calculado
    }

    // Método para mostrar todos los items en el inventario.
    // Recorre la lista e imprime la información de cada nodo.
    public void mostrarInventario() {
        if (cabeza == null) { // Si la lista está vacía
            System.out.println("Inventario vacío.");
            return;
        }
        NodoItem temp = cabeza; // Iniciar desde la cabeza
        System.out.println("Inventario:");
        while (temp != null) { // Recorrer la lista
            System.out.println("Nombre: " + temp.nombre + ", Tipo: " + temp.tipo + ", Valor: " + temp.valorOro);
            temp = temp.siguiente;
        }
    }
}
