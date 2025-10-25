/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema.matchmaking;

/**
 *
 * @author Elian
 */
public class SistemaMatchmaking {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       ColaMatchmaking cola = new ColaMatchmaking(); // Crear una nueva cola

        // Agregar 10 jugadores de prueba
        // Bloque importante: Agrega jugadores en orden de llegada, con datos variados.
        cola.agregarJugador("Jugador1", 50, "NA");
        cola.agregarJugador("Jugador2", 60, "EU");
        cola.agregarJugador("Jugador3", 70, "ASIA");
        cola.agregarJugador("Jugador4", 80, "NA");
        cola.agregarJugador("Jugador5", 90, "EU");
        cola.agregarJugador("Jugador6", 40, "ASIA");
        cola.agregarJugador("Jugador7", 30, "NA");
        cola.agregarJugador("Jugador8", 20, "EU");
        cola.agregarJugador("Jugador9", 10, "ASIA");
        cola.agregarJugador("Jugador10", 100, "NA");

        // Mostrar cola inicial
        System.out.println("Cola inicial:");
        cola.mostrarCola();

        // Probar verSiguienteEnCola()
        System.out.println("\nVer siguiente en cola:");
        cola.verSiguienteEnCola();

        // Probar contarJugadoresEnCola()
        System.out.println("\nNúmero de jugadores en cola: " + cola.contarJugadoresEnCola());

        // Probar obtenerTiempoEsperaEstimado()
        System.out.println("Tiempo de espera estimado para nuevo jugador: " + cola.obtenerTiempoEsperaEstimado() + " segundos");

        // Realizar 3 emparejamientos
        // Bloque importante: Cada llamada a emparejarDosJugadores() remueve y empareja los dos primeros.
        System.out.println("\nRealizando emparejamientos:");
        cola.emparejarDosJugadores(); // Empareja 1 y 2
        cola.emparejarDosJugadores(); // Empareja 3 y 4
        cola.emparejarDosJugadores(); // Empareja 5 y 6

        // Mostrar cola después de emparejamientos
        System.out.println("\nCola después de 3 emparejamientos:");
        cola.mostrarCola();

        // Probar contar y tiempo después
        System.out.println("\nNúmero de jugadores restantes: " + cola.contarJugadoresEnCola());
        System.out.println("Tiempo de espera estimado ahora: " + cola.obtenerTiempoEsperaEstimado() + " segundos");
    }
    }
    

