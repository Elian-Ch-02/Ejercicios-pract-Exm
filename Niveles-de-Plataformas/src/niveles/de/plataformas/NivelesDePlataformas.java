/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package niveles.de.plataformas;

/**
 *
 * @author Elian
 */
public class NivelesDePlataformas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ListaNiveles lista = new ListaNiveles();

        // Crear al menos 6 niveles
        lista.agregarNivel(1, "Nivel 1", "facil", 3);
        lista.agregarNivel(2, "Nivel 2", "medio", 2);
        lista.agregarNivel(3, "Nivel 3", "dificil", 1);
        lista.agregarNivel(4, "Nivel 4", "facil", 0);
        lista.agregarNivel(5, "Nivel 5", "medio", 3);
        lista.agregarNivel(6, "Nivel 6", "dificil", 2);

        // Mostrar niveles iniciales
        System.out.println("Niveles iniciales:");
        lista.mostrarNiveles();

        // Probar inserción en posición específica (por ejemplo, posición 3)
        lista.insertarNivelEnPosicion(3, 7, "Nivel Insertado", "medio", 1);

        // Mostrar después de la inserción
        System.out.println("\nDespués de insertar en posición 3:");
        lista.mostrarNiveles();

        // Opcional: Probar otra inserción, por ejemplo al inicio (posición 1)
        lista.insertarNivelEnPosicion(1, 8, "Nivel Insertado Inicio", "facil", 2);
        System.out.println("\nDespués de insertar en posición 1:");
        lista.mostrarNiveles();

        // Opcional: Probar inserción al final (posición length + 1)
        lista.insertarNivelEnPosicion(9, 9, "Nivel Insertado Final", "dificil", 0); // Debería mostrar "Posición fuera de rango" ya que ahora hay 8 niveles
    }
    }
    

