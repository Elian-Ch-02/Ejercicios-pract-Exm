/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventario.de.objetos.rpg;

/**
 *
 * @author Elian
 */
public class InventarioDeObjetosRPG {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ListaInventario inventario = new ListaInventario(); // Crear una nueva lista de inventario

        // Agregar al menos 5 items de prueba
        inventario.agregarItem("Espada de Fuego", "espada", 150);
        inventario.agregarItem("Poción de Vida", "poción", 50);
        inventario.agregarItem("Armadura de Hierro", "armadura", 200);
        inventario.agregarItem("Espada Larga", "espada", 100);
        inventario.agregarItem("Poción de Mana", "poción", 75);

        // Probar mostrarInventario()
        System.out.println("Inventario inicial:");
        inventario.mostrarInventario();

        // Probar calcularValorTotal()
        int total = inventario.calcularValorTotal();
        System.out.println("\nValor total del inventario: " + total + " monedas de oro");

        // Probar buscarPorTipo()
        System.out.println("\nBúsqueda por tipo 'espada':");
        inventario.buscarPorTipo("espada");

        // Probar eliminarItem()
        System.out.println("\nEliminando 'Poción de Vida'...");
        inventario.eliminarItem("Poción de Vida");

        // Mostrar inventario después de eliminar
        System.out.println("\nInventario después de eliminar:");
        inventario.mostrarInventario();

        // Probar calcularValorTotal() nuevamente después de eliminar
        total = inventario.calcularValorTotal();
        System.out.println("\nValor total después de eliminar: " + total + " monedas de oro");

        // Probar buscarPorTipo() con un tipo que no existe
        System.out.println("\nBúsqueda por tipo 'escudo':");
        inventario.buscarPorTipo("escudo");
    }
    }
    

