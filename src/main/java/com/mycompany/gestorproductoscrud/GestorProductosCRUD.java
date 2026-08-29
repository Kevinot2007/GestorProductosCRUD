package com.mycompany.gestorproductoscrud;

import java.util.Scanner;

public class GestorProductosCRUD {

    static String[] nombres = new String[5];
    static double[] precios = new double[5];
    static int contador = 0;

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int opcion;

            do {
                System.out.println("\n--- Menu de la empresa productos ---");
                System.out.println("1. Agregar (Create)");
                System.out.println("2. Listar productos (Read)");
                System.out.println("3. Buscar producto (Read)");
                System.out.println("4. Actualizar precio (Update)");
                System.out.println("5. Eliminar producto (Delete)");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1 -> {
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Precio: ");
                        double precio = sc.nextDouble();

                        agregar(nombre, precio);
                    }

                    case 2 -> listar();

                    case 3 -> {
                        System.out.print("Nombre a buscar: ");
                        String nombre = sc.nextLine();

                        int idx = buscar(nombre);

                        System.out.println(
                            idx == -1
                                ? "No encontrado."
                                : "Encontrado en posición " + idx
                        );
                    }

                    case 4 -> {
                        System.out.print("Nombre a actualizar: ");
                        String nombre = sc.nextLine();

                        System.out.print("Nuevo precio: ");
                        double nuevo = sc.nextDouble();

                        actualizarPrecio(nombre, nuevo);
                    }

                    case 5 -> {
                        System.out.print("Nombre a eliminar: ");
                        String nombre = sc.nextLine();

                        eliminar(nombre);
                    }

                    case 0 -> System.out.println("Saliendo...");

                    default -> System.out.println("Opción inválida.");
                }

            } while (opcion != 0);
        }
    }

    // Crear dentro del vector
    static boolean agregar(String nombre, double precio) {
        if (contador >= nombres.length) {
            System.out.println("No hay espacio disponible.");
            return false;
        }

        nombres[contador] = nombre;
        precios[contador] = precio;
        contador++;

        return true;
    }

    // Listar dentro del vector
    static void listar() {
        if (contador == 0) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (int i = 0; i < contador; i++) {
            System.out.println(
                (i + 1) + ". " + nombres[i] + " - $" + precios[i]
            );
        }
    }

    // Buscar dentro del vector
    static int buscar(String nombre) {
        for (int i = 0; i < contador; i++) {
            if (nombres[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }

        return -1;
    }

    // Actualizar precio
    static boolean actualizarPrecio(String nombre, double nuevoPrecio) {
        int indice = buscar(nombre);

        if (indice == -1) {
            System.out.println("Producto no encontrado.");
            return false;
        }

        precios[indice] = nuevoPrecio;

        System.out.println("Precio actualizado con éxito.");
        return true;
    }

    // Eliminar producto
    static boolean eliminar(String nombre) {
        int indice = buscar(nombre);

        if (indice == -1) {
            System.out.println("Producto no encontrado.");
            return false;
        }

        // Desplazar elementos a la izquierda
        for (int i = indice; i < contador - 1; i++) {
            nombres[i] = nombres[i + 1];
            precios[i] = precios[i + 1];
        }

        // Limpiar la última posición ocupada
        nombres[contador - 1] = null;
        precios[contador - 1] = 0.0;

        contador--;

        System.out.println("Producto eliminado con éxito.");
        return true;
    }
}
