/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema.de.turnos.de.batalla;

/**
 *
 * @author Elian
 */
public class SistemaDeTurnosDeBatalla {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ColaTurnos cola = new ColaTurnos();

        // Crear 5 personajes con diferentes velocidades y atributos.
        cola.insertarPorVelocidad("Pikachu", 100, 100, 20);
        cola.insertarPorVelocidad("Bulbasaur", 90, 100, 18);
        cola.insertarPorVelocidad("Charmander", 80, 100, 25);
        cola.insertarPorVelocidad("Squirtle", 70, 100, 15);
        cola.insertarPorVelocidad("Jigglypuff", 60, 5, 10); // HP bajo para demostrar eliminación

        System.out.println("Orden inicial de turnos:");
        cola.mostrarOrdenTurnos();

        // Simular 3 rondas de batalla completas.
        // Bloque importante: Para cada ronda, calcula el tamaño inicial y procesa cada turno: desencola el personaje actual, realiza un ataque al siguiente en la cola (frente), actualiza HP, elimina si es necesario, y reinserta al final. Esto simula la batalla y maneja posibles eliminaciones durante la ronda.
        for (int ronda = 1; ronda <= 3; ronda++) {
            System.out.println("\n--- Ronda " + ronda + " ---");
            int initialSize = cola.getSize();
            for (int turn = 0; turn < initialSize; turn++) {
                NodoPersonaje actual = cola.siguienteTurno();
                if (actual == null) break;
                System.out.println("\nTurno de " + actual.nombre);
                if (cola.frente != null) { // Hay un target (el siguiente en la cola)
                    NodoPersonaje target = cola.frente;
                    System.out.println(actual.nombre + " ataca a " + target.nombre + " por " + actual.ataque + " de daño.");
                    target.hp -= actual.ataque;
                    System.out.println(target.nombre + " HP restante: " + target.hp);
                    if (target.hp <= 0) {
                        System.out.println(target.nombre + " ha sido derrotado!");
                        cola.eliminarDerrotado(target.nombre);
                    }
                } else {
                    System.out.println("No hay más oponentes.");
                }
                cola.reinsertarAlFinal(actual);
            }
            System.out.println("\nOrden al final de la ronda " + ronda + ":");
            cola.mostrarOrdenTurnos();
        }
    }
    
}
