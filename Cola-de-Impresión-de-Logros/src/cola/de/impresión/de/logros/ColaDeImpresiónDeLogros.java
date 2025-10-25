/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cola.de.impresión.de.logros;

/**
 *
 * @author Elian
 */
public class ColaDeImpresiónDeLogros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       ColaLogros cola = new ColaLogros(); // Crear una nueva cola

        // Agregar 8 logros de diferentes rarezas
        // Bloque importante: Agrega logros en orden, con rarezas variadas para probar filtrado.
        cola.agregarLogro("Primer Paso", "Completa el tutorial", 50, "común");
        cola.agregarLogro("Explorador", "Visita 5 mapas", 100, "raro");
        cola.agregarLogro("Guerrero Épico", "Derrota 10 enemigos", 200, "épico");
        cola.agregarLogro("Leyenda Viva", "Alcanza nivel 50", 500, "legendario");
        cola.agregarLogro("Coleccionista", "Recoge 20 items", 150, "raro");
        cola.agregarLogro("Superviviente", "Sobrevive 10 minutos", 80, "común");
        cola.agregarLogro("Maestro de Armas", "Usa todas las armas", 300, "épico");
        cola.agregarLogro("Dios del Juego", "Completa el juego al 100%", 1000, "legendario");

        // Mostrar cola completa inicial
        System.out.println("Cola inicial de logros:");
        cola.mostrarColaCompleta();

        // Probar contarLogrosPendientes()
        System.out.println("\nLogros pendientes: " + cola.contarLogrosPendientes());

        // Probar filtrarPorRareza()
        System.out.println("Número de logros 'raro': " + cola.filtrarPorRareza("raro"));

        // Probar calcularPuntosTotales()
        System.out.println("Puntos totales: " + cola.calcularPuntosTotales());

        // Mostrar y remover logros uno por uno
        System.out.println("\nMostrando logros uno por uno:");
        for (int i = 0; i < 8; i++) { // Llamar 8 veces para vaciar la cola
            cola.mostrarSiguienteLogro();
        }

        // Verificar después de mostrar todos
        System.out.println("\nLogros pendientes después: " + cola.contarLogrosPendientes());
    }
    
}
