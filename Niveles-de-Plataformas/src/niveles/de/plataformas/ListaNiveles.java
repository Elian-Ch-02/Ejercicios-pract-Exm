/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niveles.de.plataformas;

/**
 *
 * @author Elian
 */
public class ListaNiveles {
    
    private NodoNivel cabeza;

    public ListaNiveles() {
        this.cabeza = null;
    }

    public void agregarNivel(int numero, String nombre, String dificultad, int estrellas) {
        NodoNivel nuevo = new NodoNivel(numero, nombre, dificultad, estrellas);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoNivel temp = cabeza;
            while (temp.siguiente != null) {
                temp = temp.siguiente;
            }
            temp.siguiente = nuevo;
        }
    }

    public void insertarNivelEnPosicion(int posicion, int numero, String nombre, String dificultad, int estrellas) {
        if (posicion <= 0) {
            System.out.println("Posición inválida");
            return;
        }
        NodoNivel nuevo = new NodoNivel(numero, nombre, dificultad, estrellas);
        if (posicion == 1) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
            return;
        }
        NodoNivel temp = cabeza;
        int count = 1;
        while (temp != null && count < posicion - 1) {
            temp = temp.siguiente;
            count++;
        }
        if (temp == null) {
            System.out.println("Posición fuera de rango");
            return;
        }
        nuevo.siguiente = temp.siguiente;
        temp.siguiente = nuevo;
    }

    public void actualizarEstrellas(int numero, int nuevasEstrellas) {
        NodoNivel temp = cabeza;
        while (temp != null) {
            if (temp.numero == numero) {
                temp.estrellas = nuevasEstrellas;
                return;
            }
            temp = temp.siguiente;
        }
        // Si no se encuentra, no hacer nada
    }

    public ListaNiveles obtenerNivelesPorDificultad(String dificultad) {
        ListaNiveles result = new ListaNiveles();
        NodoNivel temp = cabeza;
        while (temp != null) {
            if (temp.dificultad.equalsIgnoreCase(dificultad)) {
                result.agregarNivel(temp.numero, temp.nombre, temp.dificultad, temp.estrellas);
            }
            temp = temp.siguiente;
        }
        return result;
    }

    public int contarEstrellasTotales() {
        int sum = 0;
        NodoNivel temp = cabeza;
        while (temp != null) {
            sum += temp.estrellas;
            temp = temp.siguiente;
        }
        return sum;
    }

    public void mostrarNiveles() {
        NodoNivel temp = cabeza;
        while (temp != null) {
            System.out.println("Numero: " + temp.numero + ", Nombre: " + temp.nombre + 
                               ", Dificultad: " + temp.dificultad + ", Estrellas: " + temp.estrellas);
            temp = temp.siguiente;
        }
    }
    
}
