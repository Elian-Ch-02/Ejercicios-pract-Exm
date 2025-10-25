/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package historial.de.partidas;

/**
 *
 * @author Elian
 */
public class HistorialDePartidas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       PilaHistorial historial = new PilaHistorial(); // Crear una nueva pila de historial

        // Registrar al menos 7 partidas de prueba
        // Bloque importante: Las partidas se agregan en orden cronológico, pero la pila las maneja LIFO.
        historial.registrarPartida("Mapa1", "victoria", 100, 10);
        historial.registrarPartida("Mapa2", "derrota", 50, 15);
        historial.registrarPartida("Mapa3", "victoria", 120, 12);
        historial.registrarPartida("Mapa4", "victoria", 80, 8);
        historial.registrarPartida("Mapa5", "derrota", 30, 20);
        historial.registrarPartida("Mapa6", "victoria", 150, 14);
        historial.registrarPartida("Mapa7", "victoria", 110, 11);

        // Probar mostrarHistorialCompleto()
        historial.mostrarHistorialCompleto();

        // Probar verUltimaPartida()
        System.out.println("\nVer última partida:");
        historial.verUltimaPartida();

        // Probar calcularRachaVictorias()
        int racha = historial.calcularRachaVictorias();
        System.out.println("\nRacha de victorias consecutivas: " + racha);

        // Probar obtenerPromedioPuntos()
        double promedio = historial.obtenerPromedioPuntos();
        System.out.println("\nPromedio de puntos: " + promedio);

        // Opcional: Registrar otra partida para probar dinámica
        historial.registrarPartida("Mapa8", "derrota", 60, 16);
        System.out.println("\nDespués de registrar una nueva derrota:");
        historial.verUltimaPartida();
        racha = historial.calcularRachaVictorias();
        System.out.println("Racha de victorias consecutivas: " + racha);
    }
    }
    
