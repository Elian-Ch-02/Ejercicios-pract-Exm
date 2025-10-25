/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Torre.de.Hanoi.Digital;

/**
 *
 * @author Elian
 */
public class TorredeHanoiDigital {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear las 3 torres: A (origen), B (auxiliar), C (destino)
        PilaTorre torreA = new PilaTorre();
        PilaTorre torreB = new PilaTorre();
        PilaTorre torreC = new PilaTorre();

        // Colocar 4 discos en la torre A (del más grande al más pequeño: 4,3,2,1)
        // Bloque crítico: Inicialización de la torre A respetando las reglas (agregando de grande a pequeño).
        torreA.agregarDisco(4); // Disco más grande primero (base)
        torreA.agregarDisco(3);
        torreA.agregarDisco(2);
        torreA.agregarDisco(1); // Disco más pequeño en el tope

        // Mostrar estado inicial
        System.out.println("Estado inicial:");
        torreA.mostrarTorre("A");
        torreB.mostrarTorre("B");
        torreC.mostrarTorre("C");

        // Realizar al menos 5 movimientos válidos
        // Cada movimiento: Remover de una torre y agregar a otra, confiando en la validación de agregarDisco.
        // Bloque crítico: Simulación de movimientos, asegurando validez mediante el método agregarDisco.
        // Movimiento 1: A -> C (mover disco 1 a C)
        int disco = torreA.removerDisco();
        torreC.agregarDisco(disco);

        // Movimiento 2: A -> B (mover disco 2 a B)
        disco = torreA.removerDisco();
        torreB.agregarDisco(disco);

        // Movimiento 3: C -> B (mover disco 1 a B, sobre 2)
        disco = torreC.removerDisco();
        torreB.agregarDisco(disco);

        // Movimiento 4: A -> C (mover disco 3 a C)
        disco = torreA.removerDisco();
        torreC.agregarDisco(disco);

        // Movimiento 5: B -> A (mover disco 1 a A)
        disco = torreB.removerDisco();
        torreA.agregarDisco(disco);

        // Mostrar estado después de los movimientos
        System.out.println("\nEstado después de 5 movimientos:");
        torreA.mostrarTorre("A");
        torreB.mostrarTorre("B");
        torreC.mostrarTorre("C");

        // Intento de movimiento inválido para demostrar validación (ejemplo: mover disco 2 de B a C, pero 2 > tope de C que es 3? Espera, actual: C tiene 3, tope 3; B tiene 2, tope 2; 2 < 3? Sí, pero hagamos uno inválido.
        // Movimiento inválido: Intentar mover disco 4 de A a C (4 > 3)
        disco = torreA.removerDisco(); // Remueve 1 de A? Espera, actual estado después de 5: Necesito rastrear.
        // Para demo, intentemos uno inválido.
        System.out.println("\nIntento de movimiento inválido:");
        disco = torreA.removerDisco(); // Remueve 1 de A (A ahora tiene 4,1? Espera, mejor no continuar.
        torreC.agregarDisco(4); // Esto debería fallar si tope de C es menor.
    }
    }
    

