/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package historial.de.partidas;

/**
 *
 * @author Elian
 */
public class PilaHistorial {
    private NodoPartida cabeza; // Referencia a la última partida (tope de la pila)

    // Constructor para inicializar la pila vacía.
    public PilaHistorial() {
        this.cabeza = null;
    }

    // Método para registrar una nueva partida (push).
    // Crea un nuevo nodo y lo coloca en el tope de la pila.
    // Bloque importante: Actualiza la cabeza para mantener el orden LIFO (última partida primero).
    public void registrarPartida(String mapa, String resultado, int puntos, int duracion) {
        NodoPartida nueva = new NodoPartida(mapa, resultado, puntos, duracion); // Crear nuevo nodo
        nueva.siguiente = cabeza; // Enlazar la nueva partida a la anterior (actual cabeza)
        cabeza = nueva; // Actualizar la cabeza a la nueva partida
    }

    // Método para ver la última partida sin removerla (peek).
    // Muestra la información de la partida en el tope.
    // Bloque importante: Verifica si la pila está vacía antes de acceder a la cabeza para evitar errores.
    public void verUltimaPartida() {
        if (cabeza == null) { // Verificar si no hay partidas
            System.out.println("No hay partidas registradas.");
            return;
        }
        System.out.println("Última partida: Mapa: " + cabeza.mapa + ", Resultado: " + cabeza.resultado +
                           ", Puntos: " + cabeza.puntos + ", Duración: " + cabeza.duracion + " min");
    }

    // Método para calcular la racha de victorias consecutivas desde el tope.
    // Cuenta cuántas victorias hay seguidas empezando desde la última partida.
    // Bloque importante: Recorre la pila desde la cabeza, contando mientras el resultado sea "victoria", y se detiene al encontrar una "derrota" o al final.
    public int calcularRachaVictorias() {
        int racha = 0; // Inicializar contador de racha
        NodoPartida temp = cabeza; // Iniciar desde el tope
        while (temp != null) { // Recorrer la pila
            if (temp.resultado.equalsIgnoreCase("victoria")) { // Si es victoria, incrementar racha
                racha++;
            } else { // Si es derrota, detener la racha
                break;
            }
            temp = temp.siguiente; // Avanzar a la partida anterior
        }
        return racha; // Retornar la longitud de la racha
    }

    // Método para obtener el promedio de puntos de todas las partidas.
    // Calcula la suma de puntos y divide por el número de partidas.
    // Bloque importante: Recorre toda la pila para sumar puntos y contar partidas, maneja el caso de pila vacía para evitar división por cero.
    public double obtenerPromedioPuntos() {
        if (cabeza == null) { // Si no hay partidas, promedio es 0
            return 0.0;
        }
        int suma = 0; // Suma total de puntos
        int count = 0; // Contador de partidas
        NodoPartida temp = cabeza; // Iniciar desde el tope
        while (temp != null) { // Recorrer la pila
            suma += temp.puntos; // Sumar puntos de la partida actual
            count++; // Incrementar contador
            temp = temp.siguiente; // Avanzar
        }
        return (double) suma / count; // Calcular y retornar promedio
    }

    // Método para mostrar el historial completo.
    // Imprime todas las partidas desde la más reciente hasta la más antigua.
    // Bloque importante: Recorre la pila desde la cabeza, imprimiendo cada nodo para mostrar el orden LIFO.
    public void mostrarHistorialCompleto() {
        if (cabeza == null) { // Verificar si está vacía
            System.out.println("Historial vacío.");
            return;
        }
        NodoPartida temp = cabeza; // Iniciar desde el tope
        System.out.println("Historial de partidas (de más reciente a más antigua):");
        while (temp != null) { // Recorrer la pila
            System.out.println("Mapa: " + temp.mapa + ", Resultado: " + temp.resultado +
                               ", Puntos: " + temp.puntos + ", Duración: " + temp.duracion + " min");
            temp = temp.siguiente; // Avanzar
        }
    }
}
